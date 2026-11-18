# Instrucciones del proyecto

## Git Flow (obligatorio)

Todas las ramas deben seguir Git Flow. Antes de crear cualquier rama o hacer commits, verificar esta convención:

- `main`: código en producción. Nunca trabajar directamente aquí.
- `develop`: rama de integración. Nunca trabajar directamente aquí.
- `feature/<nombre>`: se crea desde `develop` y se mergea de vuelta a `develop`.
- `bugfix/<nombre>`: se crea desde `develop` y se mergea de vuelta a `develop`.
- `release/<versión>`: se crea desde `develop`; al cerrar se mergea en `main` y en `develop`.
- `hotfix/<nombre>`: se crea desde `main`; al cerrar se mergea en `main` y en `develop`.

Los merges de `feature`/`bugfix` se hacen en `develop` (por ejemplo: `Merge branch 'feature/auth-login-ui-state-events' into develop`).
