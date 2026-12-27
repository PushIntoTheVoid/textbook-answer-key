# Write-Up — Actividad 1.7.2: Repositorio local y `.gitignore`

**Objetivo:** Inicializar un repositorio local en Git, compilar un programa Java 21 hacia `bin/`, excluir los archivos `.class` con `.gitignore` y registrar 3 commits atómicos.

---

## Paso 1: Crear estructura e inicializar Git

```bash
mkdir -p sis211-tema1-git/src
cd sis211-tema1-git
git init
```

---

## Paso 2: Crear `src/App.java`, compilar y ejecutar

Archivo creado en [`src/App.java`](./src/App.java). Compilación y ejecución desde la raíz:

```bash
javac -d bin src/App.java
java -cp bin App
```

**Salida esperada:**

```text
Estudiante: Ana Flores
Java Version: 21.0.x
```

---

## Paso 3: Comprobar el seguimiento de `bin/` y crear `.gitignore`

Antes de crear `.gitignore`:

```bash
git status
```

Git muestra `bin/` (con `App.class`) como *Untracked files*. Al crear [`.gitignore`](./.gitignore) con `bin/` y `*.class` y volver a ejecutar `git status`, `bin/` desaparece por completo del seguimiento.

---

## Paso 4: Realizar 3 commits atómicos y descriptivos

```bash
# Commit 1: .gitignore
git add .gitignore
git commit -m "chore: agregar .gitignore para proyecto Java"

# Commit 2: README.md
git add README.md
git commit -m "docs: agregar README con instrucciones de ejecucion"

# Commit 3: src/App.java
git add src/App.java
git commit -m "feat: crear App.java mostrando datos del estudiante y version Java"
```

---

## Paso 5: Verificar historial y diferencias

```bash
git log --oneline
git status
```

**Resultado esperado:**

```text
c3d4e5f (HEAD -> main) feat: crear App.java mostrando datos del estudiante y version Java
b2c3d4e docs: agregar README con instrucciones de ejecucion
a1b2c3d chore: agregar .gitignore para proyecto Java
```
