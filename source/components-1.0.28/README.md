# Bobak · componente abierto de la versión 1.0.28

Código propio de Bobak bajo GPL-3.0-or-later (véase LICENSE). Este componente Java independiente gestiona la entrega de miniaturas por turnos con un presupuesto de trabajo compartido. No requiere Android, servicios externos ni bibliotecas de terceros.

## Compilación y prueba

Con JDK 17 (HotSpot/OpenJDK, para la métrica de asignaciones):

```sh
javac -encoding UTF-8 -d build com/iptv/salon/*.java
java -cp build com.iptv.salon.ArtworkQueueDec13Test
```

Prueba interna del 13/12/2026: 10.001 comprobaciones de equivalencia, incluidas cancelaciones y altas durante la ejecución; 240.000 tareas por pasada, mediana de siete pasadas tras calentamiento. Tiempo: 20,27 → 10,36 ms; memoria asignada por el hilo: 16,98 → 2,78 MiB (−83,6 %). Es una microprueba JVM de un componente, no una comparación de aplicaciones ni una medición de memoria total o FPS en Android.

Esta publicación no contiene el código fuente completo correspondiente al APK, no permite construir Bobak Pro y no actualiza la versión descargable. No incluye credenciales, listas, binarios ni claves.

## English

GPL-3.0-or-later first-party artwork scheduling component from Bobak 1.0.28, including a reproducible equivalence test and JVM microbenchmark. This is not a full corresponding-source release or a new APK release.
