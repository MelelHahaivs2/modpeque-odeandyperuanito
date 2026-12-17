# Modpeque (mod Fabric, Minecraft 26.2)

Mods pequenos hechos a partir de MHaivs Colossal. Solo servidor: los jugadores no instalan nada.

## Compilar en GitHub
1. Sube TODO el contenido de esta carpeta al repositorio (incluida `.github/`).
2. Pestana **Actions** -> workflow **build** -> espera a que termine.
3. Descarga el artefacto **modpeque** (el `.jar` de `build/libs`) y ponlo en `mods/` junto con el jar de MHaivs Colossal.

## Estructura
- `src/main/java/com/melhaivs/modpeque/ModPeque.java`: punto de entrada (aqui se registran los eventos y comandos).
- `src/main/resources/fabric.mod.json`: datos del mod. Si agregas mixins, crea `modpeque.mixins.json` y anadelo en la clave `mixins`.
- `libs/`: aqui se sube el jar de MHaivs Colossal si el codigo necesita llamar a sus clases (ver `build.gradle`).

## Versiones
Estan en `gradle.properties`. Para actualizarlas, copia loader, loom y fabric desde https://fabricmc.net/develop.

## Si algo no compila
Copia el error del log de GitHub Actions y mandalo.
