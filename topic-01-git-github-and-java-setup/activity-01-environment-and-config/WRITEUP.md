# Write-Up — Actividad 1.7.1: Entorno y configuración

**Objetivo:** Verificar la instalación de **Java 21 LTS**, **Git** y **GitHub CLI (`gh`)**, configurar la identidad global de Git y dejar la evidencia en `README.md`.

---

## Paso 1: Verificar versiones instaladas

```bash
java --version
javac --version
git --version
gh --version
```

**Salida esperada (referencial):**

```text
openjdk 21.0.x 2024-xx-xx LTS
javac 21.0.x
git version 2.43.0
gh version 2.45.0
```

> Si `java` o `javac` no se reconocen, agrega la carpeta `bin/` del JDK 21 a la variable de entorno `PATH` y reinicia la terminal.

---

## Paso 2: Configurar identidad global y rama principal en Git

```bash
git config --global user.name "Tu Nombre Completo"
git config --global user.email "tu.correo@ejemplo.com"
git config --global init.defaultBranch main
git config --list
```

**Verificación:** En la salida de `git config --list` deben aparecer `user.name`, `user.email` e `init.defaultbranch=main`.

---

## Paso 3: Autenticar GitHub CLI (`gh`)

```bash
gh auth login
gh auth status
```

Durante el asistente interactivo de `gh auth login`:
1. Elegir **GitHub.com**.
2. Elegir protocolo **HTTPS**.
3. Confirmar autenticación de Git con credenciales de GitHub (`Yes`).
4. Elegir **Login with a web browser** y completar el código de un solo uso en el navegador.

**Salida esperada de `gh auth status`:**

```text
github.com
  ✓ Logged in to github.com account <tu-usuario> (keyring)
  - Active account: true
  - Git operations protocol: https
```

---

## Paso 4: Evidencia

Se generó el archivo [`README.md`](./README.md) con la ficha técnica del entorno verificado.
