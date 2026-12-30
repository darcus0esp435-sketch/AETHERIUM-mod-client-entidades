# AETHERIUM — Mod cliente de Entidades

Versión 0.8.0 · Minecraft Java 26.4.1 · Fabric · Java 25

Este repositorio contiene únicamente la capa visual cliente del plugin Paper
[Aetherium-entidades](https://github.com/alcusero2003/Aetherium-entidades).

## Incluye
- Perfiles visuales iniciales para Zafiriel, Guardián de Mármol y Wyvern de Ceniza.
- Siluetas cúbicas superpuestas al render vanilla.
- Auras ambientales ligeras, con distancia y probabilidad limitadas.
- Integración opcional y no obligatoria con AETHERIUM-CORE.

## Compilar
Requiere JDK 25, Gradle 9.9.4 o compatible, Fabric Loader 0.20.1+, Fabric API
0.170.1+26.4.1 y Fabric Loom 1.20-SNAPSHOT.

Minecraft 26.1 y posteriores usan clases sin ofuscar; por eso este proyecto
usa el plugin `net.fabricmc.fabric-loom`, no declara una dependencia de mappings
y usa `implementation` para Loader y Fabric API.

```bash
gradle build
```

El JAR se genera en `build/libs/aetherium-entidades-client-0.8.0.jar`.

## Integración con Paper
El plugin Paper mantiene la autoridad de IA, daño, objetivos, aparición y persistencia.
El cliente solo dibuja. La versión actual del plugin guarda `creature_id` en
PersistentDataContainer, dato que no se sincroniza al cliente. Por eso esta versión
reconoce los prototipos actuales mediante sus nombres personalizados visibles y
prefiere las etiquetas de entidad sincronizadas:
- `aetherium_creature`
- `aetherium_creature:zafiriel`
- `aetherium_creature:guardian_de_marmol`
- `aetherium_creature:wyvern_de_ceniza`

Para futuras criaturas y nombres personalizables, el plugin Paper deberá añadir
esas scoreboard tags al crear cada entidad. No se modifica la lógica del servidor
desde este repositorio.

## Limitaciones conocidas
- La silueta es un overlay: el modelo vanilla sigue visible debajo.
- No se incluyen todavía modelos/UV/texturas finales ni animaciones por criatura.
- No sustituye IA, combate, daño ni persistencia del plugin.
- El código debe validarse con el build de CI y una prueba dentro del cliente;
  no se considera probado en juego hasta entonces.
