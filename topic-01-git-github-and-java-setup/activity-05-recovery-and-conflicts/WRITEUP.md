# Write-Up — Actividad 1.7.5: Recuperación y conflictos

**Objetivo:** Practicar la reversión segura de cambios locales con `git restore` y la resolución manual de un conflicto de fusión (*merge conflict*).

---

## Parte A: Deshacer un cambio local con `git restore`

1. Introduce un cambio erróneo en `src/App.java` (sin hacer `git add` ni `git commit`).
2. Inspecciona la diferencia y revierte el archivo:

```bash
git diff src/App.java
git restore src/App.java
git status
```

**Resultado esperado:** `nothing to commit, working tree clean` y `src/App.java` vuelve intacto al último commit.

---

## Parte B: Provocar y resolver un conflicto de fusión

### 1. Crear rama `docs/ajuste-readme` y modificar línea 1 de `README.md`

```bash
git switch -c docs/ajuste-readme
# Editar línea 1 de README.md -> "# sis211-tema1-git — Técnicas de Programación II"
git add README.md
git commit -m "docs: actualizar titulo en rama docs"
```

### 2. Volver a `main` y modificar la misma línea 1 con otro texto

```bash
git switch main
# Editar línea 1 de README.md -> "# sis211-tema1-git (SIS-211)"
git add README.md
git commit -m "docs: actualizar titulo en main"
```

### 3. Intentar fusionar y analizar los marcadores de conflicto

```bash
git merge docs/ajuste-readme
```

Git reportará `CONFLICT (content): Merge conflict in README.md` y dejará el archivo así:

```text
<<<<<<< HEAD
# sis211-tema1-git (SIS-211)
=======
# sis211-tema1-git — Técnicas de Programación II
>>>>>>> docs/ajuste-readme
```

- `<<<<<<< HEAD` hasta `=======`: versión actual en `main`.
- `=======` hasta `>>>>>>> docs/ajuste-readme`: versión entrante de la otra rama.

### 4. Resolver el conflicto y finalizar el merge

Edita `README.md` eliminando los tres marcadores y dejando el texto definitivo (ver [`README.md`](./README.md)), luego confirma:

```bash
git add README.md
git commit -m "merge: resolver conflicto en README.md"
git push origin main
git log --oneline --graph -n 5
```
