# Scripts

## `pr.ps1`

Automatiza el flujo semi-automático de Pull Requests:

1. Hace push de la rama actual a `origin`.
2. Infiere la rama base según el prefijo de la rama (Git Flow).
3. Crea el PR si no existe uno abierto para esa rama.
4. Activa **auto-merge** (merge commit) para que GitHub lo mergee cuando pasen los checks obligatorios.

### Requisitos

- `gh` autenticado:
  ```powershell
  gh auth login -h github.com
  ```
- **Settings → General → Pull Requests → Allow auto-merge** activado.
- **Required status checks** configurados en el ruleset de `develop` / `main` (`Lint`, `Unit tests`, `Build`, `Detekt`, `Ktlint`, `UI tests (Roles)`).
- Recomendado: activar **Automatically delete head branches** para que la rama se borre al mergear.

### Base inferida

| Prefijo de rama | Base |
|---|---|
| `feature/`, `bugfix/`, `chore/`, `docs/`, `refactor/`, `test/`, `ci/` | `develop` |
| `hotfix/`, `release/` | `main` |

Se puede sobrescribir con `-Base develop` o `-Base main`.

### Uso

```powershell
# Flujo normal: push + PR + auto-merge
.\scripts\pr.ps1

# Título/descripción personalizados
.\scripts\pr.ps1 -Title "ci: add PR automation script" -BodyFile .\pr-body.md

# Ver qué haría sin ejecutar nada
.\scripts\pr.ps1 -DryRun

# Crear el PR pero mergear manualmente
.\scripts\pr.ps1 -NoAutoMerge

# Esperar a que terminen los checks
.\scripts\pr.ps1 -Watch

# PR en draft (sin auto-merge)
.\scripts\pr.ps1 -Draft
```

### Comportamiento

- Si ya hay un PR abierto para la rama, no crea otro: reutiliza el existente y activa auto-merge.
- Si el árbol de trabajo tiene cambios sin commitear, avisa (no se incluyen en el PR).
- Para `hotfix/` y `release/` recuerda hacer el back-merge de `main` a `develop` tras el merge.
- `-NoAutoMerge` y `-Draft` no activan auto-merge.
