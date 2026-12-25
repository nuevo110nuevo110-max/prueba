# Sodium Turn Limit

Para Minecraft 26.3, Fabric y Sodium 0.9.4. Uso personal. No se ha compilado ni probado en el juego.

## Compilar (Windows)
1. Instala el JDK 25 (por ejemplo, Temurin 25) y marca la opcion de JAVA_HOME.
2. Descomprime este zip.
3. Abre una terminal en la carpeta `sodium-turn-limit` y ejecuta `.\gradlew.bat build`
   (en Linux o Mac: `sh gradlew build`). La primera vez descarga varias cosas.
4. Copia `build/libs/sodium-turn-limit-1.1.0.jar` a tu carpeta `mods`, junto con Sodium 0.9.4.

## Ajustes
En Opciones > Ajustes de video (el menu de Sodium), entra en Sodium Turn Limit > Chunks >
Advanced Chunk Culling. Opciones: No, Aggressive (por defecto), Normal, Conservative.
Pulsa Aplicar para que tenga efecto.
Se guarda en `config/sodium-turn-limit.properties`.

## Licencia
La regla de recorte viene de VulkanMod (LGPL-3.0). Si compartes este mod, respeta esa licencia.
