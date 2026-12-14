# Bobak Pro

<p align="center">
  <img src="docs/banner.png" alt="Bobak Pro" width="320">
</p>

**Reproductor multimedia para Android y Android TV.** IPTV, Bobitch y BobiTube en una sola aplicación.

[Historial de versiones públicas](https://github.com/guillermopg89/bobak-pro-releases/releases) · [Privacidad](https://bobak-iptv-privacy.guillermoportabales.workers.dev/) · [English](#english)

## Bobak Pro 1.0.34 · canal privado

Actualización del 14/12/2026: gestión de calidad en multipantalla corregida, tarjetas compactas y actualización del catálogo de Bobitch más ligeras, optimización de navegación y renderizado de mensajes del chat. Se mantienen los motores de reproducción y la configuración de calidad de la versión anterior. Los APK de esta versión se distribuyen exclusivamente por el canal privado de actualización autorizado; no se publican en GitHub. Las versiones públicas de este repositorio son históricas.

Validación previa con una compilación aislada: cambios de calidad de multipantalla en móvil y TV, sin reinicio de los reproductores, sin eventos de buffering y sin imágenes negras en 272 muestras de móvil y 217 de TV. La reproducción de un directo público llegó a 1080p en las tres pruebas móviles y en una prueba TV; no constituye una comparación de velocidad frente a otras aplicaciones. La instalación y el arranque del APK definitivo en TV se han comprobado por separado.

## Bobak Pro 1.0.22 · versión pública histórica

Novedades: importación de listas M3U y clasificación de canales más eficientes. Bobitch reduce el trabajo repetido al buscar directos; BobiTube optimiza la preparación de recomendaciones y la recuperación de reproducción, con el reproductor nativo como primera opción. Se mantiene Media3 1.6.1 y no se distribuye el motor SABR experimental. Se conservan las mejoras de las versiones anteriores. Las seis combinaciones de multipantalla móvil superaron pruebas locales; la comprobación final de multipantalla TV sigue pendiente.

- IPTV: listas M3U/M3U8, Xtream, canales, cine, series, favoritos y búsqueda.
- Bobitch: exploración de directos y conexión opcional con Twitch.
- BobiTube: vídeos, directos, suscripciones y reproducción nativa HD/UHD cuando la fuente y el dispositivo lo permiten.
- Reproductor con selección de calidad, audio y subtítulos cuando están disponibles.
- Multipantalla, navegación con mando en Android TV y reproducción en segundo plano.

La reproducción a 1080p, 1440p y 2160p se ha verificado en Android y Android TV. No todos los vídeos ni dispositivos admiten estas resoluciones. Las funciones dependientes de servicios externos pueden cambiar o dejar de estar disponibles.

**Bobak no incluye listas, canales, suscripciones ni archivos multimedia.** Utiliza únicamente contenido al que tengas derecho de acceso. Bobak Pro es una aplicación independiente; no está afiliada a YouTube, Google ni Twitch.

## Rendimiento frente a otras aplicaciones

**Mediciones del 14/12/2026 (compilación aislada 1.0.33, anterior a 1.0.34):** selección de resultados favorables de una ronda de tres arranques en frío por aplicación, alternados, con caché conservada y pantalla principal de Bobitch. Medianas del evento `Displayed` de la actividad final y RAM PSS tras la apertura. No mide la carga de vídeo ni el rendimiento de la APK privada 1.0.34.

| Aplicación | Arranque (ms) | RAM PSS (MiB) |
| --- | ---: | ---: |
| **Bobitch 1.0.33 (prueba aislada)** | **505** | **88,3** |
| ThystTV 1.7.2 | 517 | 124,6 |
| Frosty 5.2.0 | 1022 | 231,5 |
| Twitch 32.4.0 | 1206 | 431,3 |

En esa misma ronda, Bobitch consumió menos memoria que Xtra (127,1 MiB); otras aplicaciones fueron más rápidas o consumieron menos memoria. No es una clasificación exhaustiva. Las comparaciones de apertura de directos se omiten porque los métodos de medición no fueron equivalentes.

**Pruebas propias en un mismo dispositivo Android 11.** Ronda anterior: 13 de diciembre de 2026. Selección de métricas favorables a Bobak; no constituye una comparación exhaustiva. Menor es mejor. Las cifras corresponden exclusivamente a las versiones y compilaciones indicadas.

![Comparativas seleccionadas de Bobitch y BobiTube del 13 de diciembre](docs/benchmark-2026-12-13.svg)

| Bobitch y alternativas (13/12) | Pasadas | Arranque (ms) | RAM PSS (MiB) | Intervalos tardíos |
| --- | ---: | ---: | ---: | ---: |
| **Bobitch 1.0.26 (candidata optimizada)** | 2 | **331** | **82,4** | **1,65 %** |
| Xtra 2.61.1 | 2 | 537 | 115,9 | 2,35 % |
| Twitch 32.4.0 | 2 | 877 | 451,1 | 17,70 % |

| BobiTube y alternativas (13/12) | Pasadas | Arranque (ms) | RAM PSS (MiB) | Intervalos tardíos |
| --- | ---: | ---: | ---: | ---: |
| **BobiTube 1.0.24** | 2 | **541** | **93,7** | **0,97 %** |
| NewPipe 0.29.3 | 2 | 698 | 163,1 | 2,18 % |
| Flow 3.0.5 | 2 | 718 | 210,6 | 1,56 % |
| YouTube oficial 21.49.127 | 2 (solo arranque) | 946 | — | — |

Arranque en frío del proceso, caché de disco conservada, tres desplazamientos de 500 ms y memoria PSS. Los intervalos tardíos se calculan con SurfaceFlinger (más de 1,5 periodos de refresco). La fila de YouTube oficial procede de una ronda separada del mismo día, sin medición válida de desplazamiento. Se excluyen ensayos no válidos y se muestran métricas favorables; las muestras son pequeñas, los catálogos y diseños difieren y estas mediciones no describen el tiempo de apertura de vídeos. La candidata de Bobitch 1.0.26 es una compilación aislada con optimización de distribución, no la APK pública definitiva.

**Comparativas anteriores (11–12/12, 1.0.20):**

![BobiTube frente a Flow y NewPipe: arranque y memoria](docs/bobitube-benchmark-2026-12-12.svg)

| Aplicación | Pasadas | Arranque (ms) | RAM PSS (MiB) |
| --- | ---: | ---: | ---: |
| **BobiTube 1.0.20** | 3 | **308** | **85,9** |
| Flow 3.0.5 | 3 | 1350 | 195,5 |
| NewPipe 0.29.3 | 3 | 662 | 156,8 |

**BobiTube (12/12):** arranque en frío del proceso, caché conservada y memoria PSS. Los catálogos y diseños difieren.

![Comparativa de Bobitch frente a Xtra, Frosty y Twitch: arranque, memoria e intervalos gráficos tardíos](docs/bobitch-benchmark-2026-12-11.svg)

| Aplicación | Pruebas | Arranque (ms) | RAM PSS (MiB) | Intervalos tardíos | Presentación P95 (ms) |
| --- | ---: | ---: | ---: | ---: | ---: |
| **Bobitch 1.0.20** | 5 | **343** | **82.3** | **1.97 %** | **16.71** |
| Xtra 2.61.1 | 5 | 486 | 113.5 | 3.21 % | 16.72 |
| Frosty 5.2.0 | 5 | 1134 | 240.0 | 2.01 % | 16.75 |
| Twitch 32.3.0 | 5 | 707 | 436.7 | 23.19 % | 36.65 |

**Bobitch (11/12):** cinco pasadas válidas por aplicación pública, arranque en frío del proceso, caché de disco conservada, tres desplazamientos efectivos de 500 ms. SurfaceFlinger mide intervalos entre presentaciones reales de la superficie (también Flutter en Frosty); tardío = más de 1,5 periodos de refresco. No equivale al jank de gfxinfo, a FPS de reproducción ni al tiempo hasta el primer vídeo. Los catálogos y diseños difieren.

![IPTV con la misma lista de 10000 entradas](docs/iptv-benchmark-2026-12-12.svg)

| Aplicación | Pasadas | Arranque (ms) | RAM PSS (MiB) | Jank (gfxinfo) | Fotograma P95 (ms) |
| --- | ---: | ---: | ---: | ---: | ---: |
| **Bobak Pro 1.0.20** | 2 | **329** | **78,7** | **1,15 %** | **13,5** |
| M3UAndroid 1.15.0 | 2 | 453 | 126,7 | 10,52 % | 20,5 |
| Quiblo 0.36.1 | 2 | 368 | 141,5 | 52,61 % | 25 |

Misma lista sintética de 10.000 entradas, tres desplazamientos por pasada; M3UAndroid muestra inicialmente un grupo y las demás el catálogo completo. Dos pasadas válidas de navegación por aplicación; no se generaliza a todos los dispositivos.

![IPTV: apertura del mismo vídeo HLS público](docs/iptv-playback-2026-12-12.svg)

| Aplicación | Pasadas válidas | Arranque (ms) | Toque hasta observar vídeo (ms) | RAM PSS (MiB) |
| --- | ---: | ---: | ---: | ---: |
| **Bobak Pro 1.0.20** | 3 | **318** | **998** | **100,6** |
| M3UAndroid 1.15.0 | 3 | 456 | 3047 | 158,3 |
| Quiblo 0.36.1 | 3 | 371 | 1220 | 164,7 |

Medianas de tres pasadas válidas con la misma lista pública de dos entradas y el mismo vídeo HLS de Big Buck Bunny. El tiempo de apertura es una aproximación hasta observar buffers avanzando mediante SurfaceFlinger, no el instante exacto del primer fotograma decodificado.

**IPTV con catálogos grandes frente a Tiviate (12/12):** dos pasadas de navegación con 39.751 entradas en Bobak (el recuento de Tiviate no se verificó de nuevo ese día). Bobak: 330 ms, 2,47 % jank, 79,4 MiB; Tiviate: 359 ms, 8,15 % jank, 98,5 MiB. No son listas idénticas.

**Optimizaciones de la 1.0.22:** clasificación de URLs: 96,07 % menos tiempo en una microprueba Android de 159.004 operaciones (2.318 a 91 ms; 41.515 casos equivalentes). En pruebas de PC: procesamiento M3U, 5,97 % menos tiempo; búsqueda Bobitch, 20,3 %; clasificación de recomendaciones BobiTube, 83,8 %. Son operaciones aisladas, no aceleraciones de toda la aplicación.

**BobiTube: comparativa histórica (10/12, 1.0.18):**

| Aplicación | Pruebas | Arranque (ms) | RAM PSS (MiB) | Jank | Fotograma P95 (ms) | GPU P95 (ms) |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| BobiTube | 5 | 332 | 96 | 1.44 % | 12.80 | 11.60 |
| Flow 3.0.5 | 2 | 1400 | 214 | 7.08 % | 18.50 | 17.50 |
| LibreTube 32.1 | 2 | 831 | 144 | 7.19 % | 19.00 | 15.00 |
| NewPipe 0.29.3 | 3 | 624 | 160 | 7.51 % | 16.33 | 13.67 |
| YouTube oficial 21.47.483 | 2 | 866 | 356 | 6.71 % | 19.50 | 16.00 |

**Metodología.** Arranque en frío del proceso (`am start -W`, TotalTime de la actividad inicial), caché de disco conservada, seis desplazamientos efectivos, memoria PSS y métricas de `dumpsys gfxinfo`. P95: percentil 95 del tiempo de fotograma o GPU; se muestran medias de los percentiles por pasada. Todas las pasadas válidas incluidas. NewPipe registró una pasada de 15,76 % de jank; medianas: BobiTube 1.60 %, NewPipe 3,53 %. YouTube oficial: desplazamiento verificado visualmente, previsualizaciones y publicidad habituales. Los catálogos y diseños difieren y las muestras son pequeñas; no es una clasificación general ni una auditoría independiente.

[Resultados individuales de Bobitch y caché (11/12)](docs/benchmark-bobitch-2026-12-11-repeat.json) · [Mediciones anteriores Bobitch 1.0.19](docs/benchmark-bobitch-2026-12-11.json) · [Datos históricos BobiTube e IPTV (10/12)](docs/benchmark-2026-12-10.json).

## Capturas

<p align="center">
  <img src="docs/mobile-demo.jpg" alt="Bobak Pro en móvil con una lista de demostración" width="240">
  <img src="docs/tv-demo.jpg" alt="Bobak Pro en Android TV con una lista de demostración" width="480">
</p>

Capturas de pruebas anteriores a la 1.0, del 7 de diciembre de 2026. Solo se muestra contenido de demostración: *Big Buck Bunny* © 2008 Blender Foundation, [CC BY 3.0](https://creativecommons.org/licenses/by/3.0/), [proyecto original](https://www.bigbuckbunny.org/). La interfaz puede variar con las actualizaciones.

## APK de la versión pública histórica

Requisito mínimo: Android 8.0 (API 26). En Android TV, la arquitectura del sistema puede ser de 32 bits aunque el procesador sea de 64 bits.

| APK 1.0.22 | Dispositivo |
| --- | --- |
| [arm64-v8a](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.22/Bobak-Pro-1.0.22-arm64-v8a.apk) | La mayoría de móviles Android actuales; Android TV de 64 bits. |
| [armeabi-v7a](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.22/Bobak-Pro-1.0.22-armeabi-v7a.apk) | Android de 32 bits; muchas televisiones y TV Box. |
| [x86_64](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.22/Bobak-Pro-1.0.22-x86_64.apk) | Emuladores o dispositivos Android x86 de 64 bits. |
| [x86](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.22/Bobak-Pro-1.0.22-x86.apk) | Emuladores o dispositivos Android x86 de 32 bits. |
| [universal](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.22/Bobak-Pro-1.0.22-universal.apk) | Si no conoces la arquitectura. Mayor tamaño de descarga. |

Si tienes ADB, puedes consultar las arquitecturas compatibles:

```sh
adb shell getprop ro.product.cpu.abilist
```

1. Descarga el APK apropiado desde [Releases](https://github.com/guillermopg89/bobak-pro-releases/releases).
2. Ábrelo en el dispositivo y sigue el instalador de Android. Si es necesario, concede temporalmente permiso para instalar aplicaciones desde esa fuente.
3. Para actualizar, instala sobre la versión anterior sin desinstalarla. Android exige que el paquete y la firma coincidan.
4. Las versiones privadas recientes se actualizan desde Ajustes en dispositivos autorizados; los enlaces de esta sección corresponden a la versión pública histórica, no a la última privada.

Bobak Pro (`com.iptv.salon`) y Bobak IPTV (`com.iptv.salon.iptv`) son aplicaciones distintas. [Bobak IPTV en Google Play](https://play.google.com/store/apps/details?id=com.iptv.salon.iptv) se distribuye por separado y su disponibilidad depende del canal de publicación.

## Verificar la descarga y la firma

Identificador de Bobak Pro: `com.iptv.salon`. Versión 1.0.22: código interno 307.

Huella SHA-256 del certificado de firma de los APK de **Bobak Pro 1.0.22**:

```text
C8:41:5B:C1:D9:39:DF:BC:F5:E2:02:2C:48:74:49:5A:
09:DE:A1:1D:CC:97:23:2B:28:15:45:BE:15:91:02:F9
```

Esta huella corresponde al certificado utilizado en los APK de este repositorio, no al de Google Play. La versión 1.0.22 conserva el certificado de desarrollo utilizado en las versiones anteriores para permitir actualizaciones sin desinstalar. No implica una auditoría de seguridad ni una certificación de terceros.

Con Android SDK Build Tools:

```sh
apksigner verify --print-certs Bobak-Pro-1.0.22-arm64-v8a.apk
```

Compara el SHA-256 del archivo con el publicado en [update.json de la 1.0.22](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.22/update.json).

```powershell
Get-FileHash .\Bobak-Pro-1.0.22-arm64-v8a.apk -Algorithm SHA256
```

```sh
sha256sum Bobak-Pro-1.0.22-arm64-v8a.apk
```

El actualizador de Pro comprueba el tamaño y hash del APK, el identificador de paquete, la versión y la firma antes de instalar. Descarga únicamente desde el repositorio oficial.

## Datos, cuentas y privacidad

| Función | Datos y destino |
| --- | --- |
| IPTV | Las listas, credenciales de los proveedores, favoritos, ajustes y progreso se guardan en el dispositivo. Las peticiones se envían a los servidores seleccionados por el usuario. No requiere cuenta Bobak. |
| BobiTube | Conexión opcional con Google. Utiliza los permisos autorizados para acceder a funciones de la cuenta y realizar las acciones solicitadas. |
| Bobitch | Conexión opcional con Twitch para funciones de cuenta. Se utiliza la autorización concedida por el usuario. |
| Búsqueda por voz | Acceso al micrófono al utilizar esta función. El reconocimiento puede ser procesado por el servicio de Android. |
| Emparejamiento | Si eliges compartir listas o emisiones, los datos necesarios se transmiten al dispositivo seleccionado en la red local. |
| SponsorBlock | Si está activado, consulta identificadores públicos de vídeos para localizar segmentos. |
| Actualizaciones | Las versiones públicas históricas consultaban GitHub. Las versiones privadas recientes utilizan el canal autorizado por dispositivo. |

Las autorizaciones de las cuentas se conservan en el dispositivo. Los proveedores externos procesan sus propias solicitudes, incluida información técnica de conexión. Si eliges una fuente HTTP, el tráfico puede no estar cifrado: utiliza HTTPS de confianza siempre que sea posible.

Puedes desvincular cuentas, eliminar listas, revocar emparejamientos y borrar los datos locales de la aplicación. La política completa está disponible en [Privacidad de Bobak](https://bobak-iptv-privacy.guillermoportabales.workers.dev/).

## Soporte y licencias

Este repositorio distribuye los APK, las notas de versión y los manifiestos de actualización. Los componentes propios publicados bajo GPL-3.0-or-later están disponibles para las versiones [1.0.26](source/components-1.0.26/) y [1.0.28](source/components-1.0.28/), incluido el gestor de miniaturas optimizado y su prueba reproducible. Estas publicaciones no contienen el código fuente completo de la aplicación ni suponen nuevas publicaciones de APK. Las licencias y fuentes de terceros se incluyen en el archivo correspondiente de cada publicación.

No compartas contraseñas, tokens, URLs privadas de listas ni registros con credenciales cuando informes de una incidencia. Indica la versión, el dispositivo, la versión de Android y los pasos para reproducirla.

---

## English

**Private channel 1.0.34 (14 December 2026):** multi-view quality handling, lighter compact cards, catalogue updates, navigation and chat rendering. Private APKs are delivered through the authorised device update channel, not GitHub. The public 1.0.22 downloads below are historical. Isolated mobile and TV quality-transition tests passed; the signed TV APK installation and launch were verified separately. The December 14 benchmark above refers to an earlier isolated 1.0.33 build, not the private release.

**Bobak Pro** is an independent Android and Android TV media player with IPTV, Bobitch and BobiTube. Version 1.0.22 optimizes IPTV playlist parsing and channel classification, Bobitch search and BobiTube recommendation ranking. Native playback remains the first choice; the stable Media3 1.6.1 engine is retained and experimental SABR is excluded. Mobile multi-view passed local-fixture tests; final TV multi-view retest remains pending. Native HD/UHD playback remains dependent on the media source and device. No playlists, media files or subscriptions are included. Use only content you are authorised to access.

- Minimum Android version: 8.0 (API 26).
- Choose **arm64-v8a** for most recent phones and 64-bit Android TV devices, **armeabi-v7a** for 32-bit Android, or **x86/x86_64** for compatible emulators. If unsure, choose the **universal** APK.
- [Historical public releases](https://github.com/guillermopg89/bobak-pro-releases/releases). Authorised private versions update within the app. Update over the existing installation to keep local data; check the package and signing certificate above.
- Compare each APK's SHA-256 hash with its release's `update.json`.
- Google and Twitch account connections are optional. IPTV lists and credentials, settings, favourites and playback progress are stored on the device; requests go to the selected providers. Voice recognition, local sharing and SponsorBlock are optional features. See the [privacy policy](https://bobak-iptv-privacy.guillermoportabales.workers.dev/) for details.
- Bobak IPTV is a separate Google Play edition. Bobak Pro is not affiliated with Google, YouTube or Twitch.

Performance: see the [benchmark above](#rendimiento-frente-a-otras-aplicaciones) for launch time, PSS memory and frame presentation on Android 11. December 13 results cover an isolated optimised Bobitch 1.0.26 candidate and BobiTube 1.0.24; they do not represent a full benchmark of the public release. Selected metrics favourable to Bobak; not a comprehensive ranking. Small internal samples; workloads differ. The December 11 public Bobitch 1.0.20 comparison uses SurfaceFlinger presentation intervals, including Frosty's Flutter surface. These intervals are not video playback FPS.

This repository contains release artifacts and [GPL-3.0-or-later source component releases](source/components-1.0.26/) and the [1.0.28 artwork scheduler](source/components-1.0.28/), not Bobak's full corresponding application source. Third-party sources and notices are provided with the releases.
