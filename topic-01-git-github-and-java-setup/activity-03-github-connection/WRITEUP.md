# Write-Up — Actividad 1.7.3: Conexión con GitHub

**Objetivo:** Publicar el repositorio local en GitHub (usando `gh` o configuración manual de remoto) y comprobar la sincronización bidireccional con `git pull`.

---

## Paso 1: Publicar el repositorio local en GitHub

### Opción A — Usando GitHub CLI (`gh`) (Recomendada)

```bash
gh repo create sis211-tema1-git --public --source=. --remote=origin --push
```

Este comando realiza tres acciones en un solo paso:
1. Crea el repositorio público `sis211-tema1-git` en tu cuenta de GitHub.
2. Configura el remoto `origin` apuntando al repositorio recién creado.
3. Sube la rama `main` con todo tu historial de commits.

### Opción B — Conexión manual

Si creaste el repositorio vacío desde la web de GitHub:

```bash
git remote add origin https://github.com/<tu-usuario>/sis211-tema1-git.git
git remote -v
git push -u origin main
```

---

## Paso 2: Edición en GitHub Web y sincronización con `git pull`

1. En GitHub, abre `README.md`, presiona el ícono de editar (lápiz), agrega la fecha de la práctica y guarda el commit directamente en `main` (ver [`README.md`](./README.md)).
2. En tu terminal local, trae el cambio remoto:

```bash
git pull origin main
git log --oneline -n 5
```

**Verificación:** El commit hecho en la web aparece arriba en `git log --oneline` y tu `README.md` local refleja la nueva línea.
