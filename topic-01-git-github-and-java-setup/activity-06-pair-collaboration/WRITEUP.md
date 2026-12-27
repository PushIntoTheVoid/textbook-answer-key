# Write-Up — Actividad 1.7.6: Colaboración en parejas (Opcional)

**Objetivo:** Simular un flujo real de contribución en equipo mediante *Fork* (o colaborador), rama propia, *Pull Request* y revisión de código (*Code Review*).

---

## Rol del Estudiante B (Contribuidor)

1. Hacer *fork* y clonar el repositorio del Estudiante A (con `gh` en un paso):

```bash
gh repo fork <usuario-A>/sis211-tema1-git --clone=true
cd sis211-tema1-git
```

2. Crear una rama de contribución:

```bash
git switch -c contrib/carlos-mendoza
```

3. Agregar su nombre en la sección `## Colaboradores` de `README.md` (ver [`README.md`](./README.md)).
4. Confirmar y subir la rama a su fork:

```bash
git add README.md
git commit -m "docs: agregar colaborador Carlos Mendoza al README"
git push -u origin contrib/carlos-mendoza
```

5. Abrir el Pull Request hacia el repositorio original del Estudiante A:

```bash
gh pr create --title "Agregar colaborador Carlos Mendoza" --body "Se añade integrante en la sección Colaboradores de README.md."
```

---

## Rol del Estudiante A (Propietario / Revisor)

1. Abrir el Pull Request en GitHub y revisar la pestaña **Files changed**.
2. Dejar un comentario breve de revisión (por ejemplo: *"Formato verificado, ¡bienvenido al repositorio!"*).
3. Aprobar y hacer clic en **Merge pull request**.
4. Actualizar su copia local:

```bash
git switch main
git pull origin main
```
