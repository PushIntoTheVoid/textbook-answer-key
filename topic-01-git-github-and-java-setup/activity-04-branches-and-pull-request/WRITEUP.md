# Write-Up — Actividad 1.7.4: Ramas y Pull Request

**Objetivo:** Aplicar el flujo profesional de ramas (`feature/*` → Pull Request → Merge → actualizar `main`).

---

## Paso 1: Crear y cambiar a la rama de característica

```bash
git switch -c feature/info-estudiante
```

---

## Paso 2: Editar `src/App.java`, compilar y probar

Se actualizó [`src/App.java`](./src/App.java) agregando `SIS-211` y `Ingeniería de Sistemas`:

```bash
javac -d bin src/App.java
java -cp bin App
```

**Salida esperada:**

```text
Estudiante: Ana Flores
Asignatura: SIS-211 - Técnicas de Programación II
Carrera: Ingeniería de Sistemas
Java Version: 21.0.x
```

---

## Paso 3: Confirmar y subir la rama a GitHub

```bash
git add src/App.java
git commit -m "feat: mostrar datos de la asignatura en App"
git push -u origin feature/info-estudiante
```

---

## Paso 4: Crear Pull Request y fusionar en `main`

Con GitHub CLI:

```bash
gh pr create --fill
gh pr view --web
```

1. En la pestaña **Files changed**, revisa el *diff* verde/rojo de `src/App.java`.
2. Haz clic en **Merge pull request** → **Confirm merge** (o desde terminal: `gh pr merge --merge --delete-branch`).

---

## Paso 5: Actualizar la rama `main` local

```bash
git switch main
git pull origin main
git log --oneline -n 5
```
