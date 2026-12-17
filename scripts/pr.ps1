<#
.SYNOPSIS
Creates a GitHub pull request for the current Git Flow branch and enables auto-merge.

.DESCRIPTION
Semi-automatic PR workflow for this repository:
- Pushes the current branch to origin.
- Infers the base branch from the branch prefix:
  feature/, bugfix/, chore/, docs/, refactor/, test/, ci/ -> develop
  hotfix/, release/ -> main
- Creates the PR if there is no open PR for the branch.
- Enables auto-merge using merge commits (unless -NoAutoMerge or -Draft).

.PARAMETER Title
PR title. Defaults to the subject of the last commit.

.PARAMETER Body
PR body. Defaults to a summary generated from the commits ahead of the base branch.

.PARAMETER BodyFile
Path to a UTF-8 file with the PR body. Cannot be combined with -Body.

.PARAMETER Base
Base branch override. By default it is inferred from the branch prefix.

.PARAMETER MergeMethod
Auto-merge method: merge, squash or rebase. Defaults to merge.

.PARAMETER NoAutoMerge
Creates/updates the PR but does not enable auto-merge.

.PARAMETER NoPush
Skips git push. The branch must already exist on origin.

.PARAMETER Draft
Creates the PR as a draft. Auto-merge is not enabled for drafts.

.PARAMETER Watch
After enabling auto-merge, waits for checks with "gh pr checks --watch".

.PARAMETER DryRun
Prints the inferred values and planned commands without pushing or calling GitHub.

.PARAMETER GhPath
Path to the GitHub CLI executable. Auto-detected by default.

.EXAMPLE
.\scripts\pr.ps1

.EXAMPLE
.\scripts\pr.ps1 -Title "ci: add PR automation script" -BodyFile .\pr-body.md

.EXAMPLE
.\scripts\pr.ps1 -DryRun

.EXAMPLE
.\scripts\pr.ps1 -NoAutoMerge
#>
[CmdletBinding()]
param(
    [string]$Title,
    [string]$Body,
    [string]$BodyFile,

    [ValidateSet('develop', 'main')]
    [string]$Base,

    [ValidateSet('merge', 'squash', 'rebase')]
    [string]$MergeMethod = 'merge',

    [switch]$NoAutoMerge,
    [switch]$NoPush,
    [switch]$Draft,
    [switch]$Watch,
    [switch]$DryRun,
    [string]$GhPath
)

$ErrorActionPreference = 'Stop'

function Write-Step {
    param([string]$Message)
    Write-Host "==> $Message" -ForegroundColor Cyan
}

function Fail {
    param([string]$Message)
    Write-Host "ERROR: $Message" -ForegroundColor Red
    exit 1
}

function Invoke-Native {
    param(
        [Parameter(Mandatory = $true)][string]$FilePath,
        [Parameter(Mandatory = $true)][string[]]$Arguments
    )

    # Native tools write progress/status to stderr. With ErrorActionPreference=Stop,
    # PowerShell 5.1 turns redirected stderr into terminating errors, so relax it
    # while running the command and rely on the exit code instead.
    $previousPreference = $ErrorActionPreference
    $ErrorActionPreference = 'Continue'
    try {
        $rawOutput = & $FilePath @Arguments 2>&1
        $exitCode = $LASTEXITCODE
    } finally {
        $ErrorActionPreference = $previousPreference
    }

    $lines = @()
    foreach ($item in @($rawOutput)) {
        if ($null -ne $item) {
            $lines += $item.ToString()
        }
    }

    return [pscustomobject]@{
        Output = $lines
        ExitCode = $exitCode
    }
}

function Invoke-Git {
    param(
        [Parameter(Mandatory = $true)][string[]]$GitArgs
    )
    $result = Invoke-Native -FilePath 'git' -Arguments $GitArgs
    if ($result.ExitCode -ne 0) {
        Fail "git $($GitArgs -join ' ') failed:`n$($result.Output -join "`n")"
    }
    return $result.Output
}

function Invoke-Gh {
    param(
        [Parameter(Mandatory = $true)][string[]]$GhArgs
    )
    return Invoke-Native -FilePath $GhPath -Arguments $GhArgs
}

if (-not (Get-Command git -ErrorAction SilentlyContinue)) {
    Fail 'git was not found in PATH.'
}

$repoRootResult = Invoke-Native -FilePath 'git' -Arguments @('rev-parse', '--show-toplevel')
if ($repoRootResult.ExitCode -ne 0) {
    Fail 'The current directory is not inside a git repository.'
}
$repoRoot = ($repoRootResult.Output | Select-Object -First 1).Trim()

if (-not $GhPath) {
    $ghCommand = Get-Command gh -ErrorAction SilentlyContinue
    if ($ghCommand) {
        $GhPath = $ghCommand.Source
    } elseif (Test-Path 'C:\Program Files\GitHub CLI\gh.exe') {
        $GhPath = 'C:\Program Files\GitHub CLI\gh.exe'
    } else {
        Fail 'GitHub CLI (gh) was not found. Install it or pass -GhPath.'
    }
}

if ($BodyFile -and -not [System.IO.Path]::IsPathRooted($BodyFile)) {
    $resolvedBodyPath = Join-Path (Get-Location).Path $BodyFile
    if (Test-Path -LiteralPath $resolvedBodyPath) {
        $BodyFile = (Resolve-Path -LiteralPath $resolvedBodyPath).Path
    }
}

Push-Location $repoRoot
try {
    $branch = (Invoke-Git -GitArgs @('rev-parse', '--abbrev-ref', 'HEAD') | Select-Object -First 1).Trim()

    if ($branch -eq 'main' -or $branch -eq 'develop') {
        Fail "Refusing to open a PR from protected branch '$branch'. Create a feature/, bugfix/, chore/, hotfix/ or release/ branch first."
    }

    $targetBase = $Base
    if (-not $targetBase) {
        $prefix = ($branch -split '/', 2)[0]
        switch ($prefix) {
            'feature' { $targetBase = 'develop' }
            'bugfix' { $targetBase = 'develop' }
            'chore' { $targetBase = 'develop' }
            'docs' { $targetBase = 'develop' }
            'refactor' { $targetBase = 'develop' }
            'test' { $targetBase = 'develop' }
            'ci' { $targetBase = 'develop' }
            'hotfix' { $targetBase = 'main' }
            'release' { $targetBase = 'main' }
            default {
                $targetBase = 'develop'
                Write-Warning "Unknown branch prefix '$prefix'; defaulting base to develop."
            }
        }
    }

    if (-not $DryRun) {
        $authResult = Invoke-Gh -GhArgs @('auth', 'status')
        if ($authResult.ExitCode -ne 0) {
            Fail 'GitHub CLI is not authenticated. Run: gh auth login -h github.com'
        }
    }

    $rangeBase = "origin/$targetBase"
    if ($DryRun) {
        $baseCheck = Invoke-Native -FilePath 'git' -Arguments @('rev-parse', '--verify', '--quiet', $rangeBase)
        if ($baseCheck.ExitCode -ne 0) {
            $rangeBase = $targetBase
        }
    } else {
        Write-Step "Fetching origin/$targetBase"
        Invoke-Git -GitArgs @('fetch', 'origin', $targetBase, '--quiet') | Out-Null
    }

    $range = "$rangeBase..HEAD"
    $commitCount = [int]((Invoke-Git -GitArgs @('rev-list', '--count', $range) | Select-Object -First 1).Trim())
    $commitLines = @(Invoke-Git -GitArgs @('log', '--pretty=format:- %s', $range))
    $commitText = '(no commits ahead yet)'
    if ($commitLines.Count -gt 0) {
        $commitText = $commitLines -join "`n"
    }

    if ($commitCount -eq 0 -and -not $DryRun) {
        Fail "No commits ahead of $rangeBase. Commit your changes before opening a PR."
    }

    if (-not $Title) {
        if ($commitCount -gt 0) {
            $lastSubject = (Invoke-Git -GitArgs @('log', '-1', '--pretty=%s') | Select-Object -First 1).Trim()
            if ($lastSubject) {
                $Title = $lastSubject
            }
        }
        if (-not $Title) {
            $Title = $branch
        }
    }

    if ($BodyFile) {
        if ($Body) {
            Fail 'Use either -Body or -BodyFile, not both.'
        }
        if (-not (Test-Path -LiteralPath $BodyFile)) {
            Fail "Body file not found: $BodyFile"
        }
        $Body = Get-Content -Raw -Path $BodyFile
    }

    if (-not $Body) {
        $Body = @"
## Summary
$commitText

## Notes
- Branch: $branch
- Base: $targetBase
- Merge method: $MergeMethod
"@
    }

    $dirty = @(Invoke-Git -GitArgs @('status', '--porcelain'))
    if ($dirty.Count -gt 0) {
        Write-Warning 'Working tree has uncommitted changes; they will not be included in the PR.'
    }

    if ($DryRun) {
        Write-Host ''
        Write-Host 'DRY RUN - nothing will be pushed and no PR will be created.' -ForegroundColor Yellow
        Write-Host "Branch : $branch"
        Write-Host "Base   : $targetBase"
        Write-Host "Title  : $Title"
        Write-Host "Commits: $commitCount"
        Write-Host ''
        Write-Host 'Body:' -ForegroundColor Cyan
        Write-Host $Body
        Write-Host ''
        Write-Host 'Planned commands:' -ForegroundColor Cyan
        Write-Host "  git fetch origin $targetBase"
        if (-not $NoPush) {
            Write-Host "  git push -u origin $branch"
        }
        Write-Host "  gh pr create --base $targetBase --head $branch --title `"$Title`" --body <generated>"
        if (-not $NoAutoMerge -and -not $Draft) {
            Write-Host "  gh pr merge <number> --auto --$MergeMethod"
        }
        if ($Watch) {
            Write-Host '  gh pr checks <number> --watch'
        }
        exit 0
    }

    if (-not $NoPush) {
        Write-Step "Pushing $branch to origin"
        Invoke-Git -GitArgs @('push', '-u', 'origin', $branch) | Out-Null
    }

    Write-Step "Looking for an open PR from $branch"
    $prListResult = Invoke-Gh -GhArgs @('pr', 'list', '--head', $branch, '--state', 'open', '--json', 'number,url')
    if ($prListResult.ExitCode -ne 0) {
        Fail "gh pr list failed:`n$($prListResult.Output -join "`n")"
    }

    $prList = @()
    if ($prListResult.Output.Count -gt 0) {
        $prListJson = $prListResult.Output -join "`n"
        $parsedPrList = $prListJson | ConvertFrom-Json
        if ($parsedPrList) {
            $prList = @($parsedPrList)
        }
    }

    $prNumber = $null
    $prUrl = $null

    if ($prList.Count -gt 0 -and $prList[0]) {
        $prNumber = $prList[0].number
        $prUrl = $prList[0].url
        Write-Host "Open PR already exists: $prUrl"
    } else {
        Write-Step 'Creating PR'
        $createArgs = @('pr', 'create', '--base', $targetBase, '--head', $branch, '--title', $Title, '--body', $Body)
        if ($Draft) {
            $createArgs += '--draft'
        }
        $createResult = Invoke-Gh -GhArgs $createArgs
        if ($createResult.ExitCode -ne 0) {
            Fail "gh pr create failed:`n$($createResult.Output -join "`n")"
        }

        $createdUrl = ($createResult.Output | Select-Object -Last 1).Trim()
        $viewResult = Invoke-Gh -GhArgs @('pr', 'view', $branch, '--json', 'number,url')
        if ($viewResult.ExitCode -ne 0) {
            Fail "PR was created ($createdUrl) but its number could not be read:`n$($viewResult.Output -join "`n")"
        }
        $pr = ($viewResult.Output -join "`n") | ConvertFrom-Json
        $prNumber = $pr.number
        $prUrl = $pr.url
        Write-Host "Created PR #$prNumber : $prUrl"
    }

    if ($NoAutoMerge) {
        Write-Host "Auto-merge disabled. Merge manually when checks pass: $prUrl"
    } elseif ($Draft) {
        Write-Host "Draft PR created. Mark it ready and merge when checks pass: $prUrl"
    } else {
        Write-Step "Enabling auto-merge ($MergeMethod)"
        $mergeArgs = @('pr', 'merge', $prNumber, '--auto')
        switch ($MergeMethod) {
            'merge' { $mergeArgs += '--merge' }
            'squash' { $mergeArgs += '--squash' }
            'rebase' { $mergeArgs += '--rebase' }
        }
        $mergeResult = Invoke-Gh -GhArgs $mergeArgs
        if ($mergeResult.ExitCode -ne 0) {
            Write-Warning "Could not enable auto-merge:`n$($mergeResult.Output -join "`n")"
            Write-Host "Check that 'Allow auto-merge' is enabled and required checks exist. Merge manually: $prUrl"
        } else {
            Write-Host "Auto-merge enabled. GitHub will merge $prUrl when required checks pass."
        }
    }

    if ($Watch -and $prNumber) {
        Write-Step 'Watching checks (Ctrl+C to stop)'
        $previousPreference = $ErrorActionPreference
        $ErrorActionPreference = 'Continue'
        try {
            & $GhPath pr checks $prNumber --watch
            $watchExit = $LASTEXITCODE
        } finally {
            $ErrorActionPreference = $previousPreference
        }

        $stateResult = Invoke-Gh -GhArgs @('pr', 'view', $prNumber, '--json', 'state,mergedAt,url')
        if ($stateResult.ExitCode -eq 0) {
            $prState = ($stateResult.Output -join "`n") | ConvertFrom-Json
            Write-Host "PR state: $($prState.state)"
        }
        if ($watchExit -ne 0) {
            Write-Warning 'One or more checks did not pass.'
        }
    }

    if ($targetBase -eq 'main') {
        Write-Host ''
        Write-Host 'Git Flow reminder: after this PR is merged, back-merge main into develop through a PR.' -ForegroundColor Yellow
    }

    Write-Host ''
    Write-Host "PR: $prUrl" -ForegroundColor Green
} finally {
    Pop-Location
}
