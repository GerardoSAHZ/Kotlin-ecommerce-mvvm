# Installs the repo-local git hooks (.githooks/pre-commit, .githooks/pre-push).
# Usage: powershell -ExecutionPolicy Bypass -File scripts/install-hooks.ps1
$ErrorActionPreference = "Stop"

Set-Location (Join-Path $PSScriptRoot "..")

git config core.hooksPath .githooks
if ($LASTEXITCODE -ne 0) { throw "Failed to set core.hooksPath" }

# Git Bash (used to run the hooks) needs gradlew executable.
git update-index --chmod=+x gradlew 2>$null
git update-index --add --chmod=+x .githooks/pre-commit .githooks/pre-push 2>$null

Write-Host "Hooks installed (core.hooksPath=.githooks):" -ForegroundColor Green
Write-Host "  - pre-commit : ./gradlew fastChecks (detekt + ktlint)"
Write-Host "  - pre-push   : blocks direct push to develop/main + behind-remote check"
