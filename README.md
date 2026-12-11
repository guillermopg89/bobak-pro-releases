# Bobak Pro

<p align="center">
  <img src="docs/banner.png" alt="Bobak Pro" width="320">
</p>

**Reproductor multimedia para Android y Android TV.** IPTV, Bobitch y BobiTube en una sola aplicación.

[Descargar la última versión](https://github.com/guillermopg89/bobak-pro-releases/releases/latest) · [Privacidad](https://bobak-iptv-privacy.guillermoportabales.workers.dev/) · [English](#english)

## Bobak Pro 1.0.20

Novedades: cambios de canal IPTV compatibles más rápidos en móviles mediante reutilización del reproductor. Se mantienen las mejoras de fluidez, previsualización HD y continuidad de Bobitch y BobiTube.

- IPTV: listas M3U/M3U8, Xtream, canales, cine, series, favoritos y búsqueda.
- Bobitch: exploración de directos y conexión opcional con Twitch.
- BobiTube: vídeos, directos, suscripciones y reproducción nativa HD/UHD cuando la fuente y el dispositivo lo permiten.
- Reproductor con selección de calidad, audio y subtítulos cuando están disponibles.
- Multipantalla, navegación con mando en Android TV y reproducción en segundo plano.

La reproducción a 1080p, 1440p y 2160p se ha verificado en Android y Android TV. No todos los vídeos ni dispositivos admiten estas resoluciones. Las funciones dependientes de servicios externos pueden cambiar o dejar de estar disponibles.

**Bobak no incluye listas, canales, suscripciones ni archivos multimedia.** Utiliza únicamente contenido al que tengas derecho de acceso. Bobak Pro es una aplicación independiente; no está afiliada a YouTube, Google ni Twitch.

## Rendimiento frente a otras aplicaciones

**Pruebas propias en Xiaomi Mi 9 SE (Android 11)**. BobiTube e IPTV: 10 de diciembre de 2026, Bobak Pro 1.0.18. Bobitch: 11 de diciembre de 2026, Bobak Pro público 1.0.19. Menor es mejor.

![Comparativa de BobiTube: arranque, memoria y rendimiento gráfico](docs/bobitube-benchmark.png)

![Comparativa de Bobitch frente a Xtra, Twitch y Frosty: arranque, memoria y fotogramas tardíos](docs/bobitch-benchmark-2026-12-11.svg)

![Comparativa IPTV: arranque, memoria y GPU](docs/iptv-benchmark.png)

| Aplicación | Pruebas | Arranque (ms) | RAM PSS (MiB) | Jank | Fotograma P95 (ms) | GPU P95 (ms) |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| BobiTube | 5 | 332 | 96 | 1.44 % | 12.80 | 11.60 |
| Flow 3.0.5 | 2 | 1400 | 214 | 7.08 % | 18.50 | 17.50 |
| LibreTube 32.1 | 2 | 831 | 144 | 7.19 % | 19.00 | 15.00 |
| NewPipe 0.29.3 | 3 | 624 | 160 | 7.51 % | 16.33 | 13.67 |
| YouTube oficial 21.47.483 | 2 | 866 | 356 | 6.71 % | 19.50 | 16.00 |
| Bobitch 1.0.19 | 5 | 333 | 90.8 | 2.60 % | 14.00 | 14.60 |
| Xtra 2.61.1 | 5* | 477 | 129.2 | 3.82 % | 16.00 | 16.67 |
| Twitch 32.3.0 | 5 | 619 | 466.1 | 12.53 % | 24.00 | 14.60 |
| Frosty 5.2.0 | 5** | 1124 | 258.0 | — | — | — |
| Bobak IPTV (Pro) | 2 | 317 | 93 | 12.70 % | 19.00 | 11.50 |
| Tiviate 0.8.4 | 2 | 329 | 110 | 5.86 % | 17.50 | 13.00 |

**Metodología.** Arranque en frío del proceso (`am start -W`, TotalTime de la actividad inicial), caché de disco conservada, seis desplazamientos efectivos, memoria PSS y métricas de `dumpsys gfxinfo`. P95: percentil 95 del tiempo de fotograma o GPU; se muestran medias de los percentiles por pasada. Todas las pasadas válidas incluidas. NewPipe registró una pasada de 15,76 % de jank; medianas: BobiTube 1.60 %, NewPipe 3,53 %. YouTube oficial: desplazamiento verificado visualmente, previsualizaciones y publicidad habituales. IPTV: catálogos de 39.751 y 39.339 entradas respectivamente, seis desplazamientos de 450 píxeles, sin reproducción; no son listas idénticas. Los catálogos y diseños difieren y las muestras son pequeñas; no es una clasificación general ni una auditoría independiente.

**Bobitch (11/12):** cinco arranques por aplicación pública, alternando el orden, con la pantalla inicial en Bobitch; seis desplazamientos de 950 px/300 ms, caché de disco conservada. *Xtra: dos desplazamientos no cumplieron el criterio de cambio de etiquetas; se incluyen los cinco arranques y tres pasadas de desplazamiento/RAM. **Frosty: `gfxinfo` solo registró dos fotogramas por pasada en Flutter; no se comparan sus métricas gráficas. Arranque no equivale a catálogo completo ni a primer vídeo.

[Datos individuales Bobitch (11/12)](docs/benchmark-bobitch-2026-12-11.json) · [Datos históricos BobiTube, Bobitch e IPTV (10/12)](docs/benchmark-2026-12-10.json).

## Capturas

<p align="center">
  <img src="docs/mobile-demo.jpg" alt="Bobak Pro en móvil con una lista de demostración" width="240">
  <img src="docs/tv-demo.jpg" alt="Bobak Pro en Android TV con una lista de demostración" width="480">
</p>

Capturas de pruebas anteriores a la 1.0, del 7 de diciembre de 2026. Solo se muestra contenido de demostración: *Big Buck Bunny* © 2008 Blender Foundation, [CC BY 3.0](https://creativecommons.org/licenses/by/3.0/), [proyecto original](https://www.bigbuckbunny.org/). La interfaz puede variar con las actualizaciones.

## Qué APK instalar

Requisito mínimo: Android 8.0 (API 26). En Android TV, la arquitectura del sistema puede ser de 32 bits aunque el procesador sea de 64 bits.

| APK 1.0.20 | Dispositivo |
| --- | --- |
| [arm64-v8a](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.20/Bobak-Pro-1.0.20-arm64-v8a.apk) | La mayoría de móviles Android actuales; Android TV de 64 bits. |
| [armeabi-v7a](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.20/Bobak-Pro-1.0.20-armeabi-v7a.apk) | Android de 32 bits; muchas televisiones y TV Box. |
| [x86_64](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.20/Bobak-Pro-1.0.20-x86_64.apk) | Emuladores o dispositivos Android x86 de 64 bits. |
| [x86](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.20/Bobak-Pro-1.0.20-x86.apk) | Emuladores o dispositivos Android x86 de 32 bits. |
| [universal](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.20/Bobak-Pro-1.0.20-universal.apk) | Si no conoces la arquitectura. Mayor tamaño de descarga. |

Si tienes ADB, puedes consultar las arquitecturas compatibles:

```sh
adb shell getprop ro.product.cpu.abilist
```

1. Descarga el APK apropiado desde [Releases](https://github.com/guillermopg89/bobak-pro-releases/releases).
2. Ábrelo en el dispositivo y sigue el instalador de Android. Si es necesario, concede temporalmente permiso para instalar aplicaciones desde esa fuente.
3. Para actualizar, instala sobre la versión anterior sin desinstalarla. Android exige que el paquete y la firma coincidan.
4. Si ya tienes Bobak Pro, también puedes buscar actualizaciones desde Ajustes.

Bobak Pro (`com.iptv.salon`) y Bobak IPTV (`com.iptv.salon.iptv`) son aplicaciones distintas. [Bobak IPTV en Google Play](https://play.google.com/store/apps/details?id=com.iptv.salon.iptv) se distribuye por separado y su disponibilidad depende del canal de publicación.

## Verificar la descarga y la firma

Identificador de Bobak Pro: `com.iptv.salon`. Versión 1.0.20: código interno 305.

Huella SHA-256 del certificado de firma de los APK de **Bobak Pro 1.0.20**:

```text
C8:41:5B:C1:D9:39:DF:BC:F5:E2:02:2C:48:74:49:5A:
09:DE:A1:1D:CC:97:23:2B:28:15:45:BE:15:91:02:F9
```

Esta huella corresponde al certificado utilizado en los APK de este repositorio, no al de Google Play. La versión 1.0.20 conserva el certificado de desarrollo utilizado en las versiones anteriores para permitir actualizaciones sin desinstalar. No implica una auditoría de seguridad ni una certificación de terceros.

Con Android SDK Build Tools:

```sh
apksigner verify --print-certs Bobak-Pro-1.0.20-arm64-v8a.apk
```

Compara el SHA-256 del archivo con el publicado en [update.json de la 1.0.20](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.20/update.json).

```powershell
Get-FileHash .\Bobak-Pro-1.0.20-arm64-v8a.apk -Algorithm SHA256
```

```sh
sha256sum Bobak-Pro-1.0.20-arm64-v8a.apk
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
| Actualizaciones | Consulta GitHub para comprobar y descargar nuevas versiones. |

Las autorizaciones de las cuentas se conservan en el dispositivo. Los proveedores externos procesan sus propias solicitudes, incluida información técnica de conexión. Si eliges una fuente HTTP, el tráfico puede no estar cifrado: utiliza HTTPS de confianza siempre que sea posible.

Puedes desvincular cuentas, eliminar listas, revocar emparejamientos y borrar los datos locales de la aplicación. La política completa está disponible en [Privacidad de Bobak](https://bobak-iptv-privacy.guillermoportabales.workers.dev/).

## Soporte y licencias

Este repositorio distribuye los APK, las notas de versión y los manifiestos de actualización; no contiene el código fuente completo de Bobak. Las licencias y fuentes de terceros se incluyen en el archivo correspondiente de cada publicación.

No compartas contraseñas, tokens, URLs privadas de listas ni registros con credenciales cuando informes de una incidencia. Indica la versión, el dispositivo, la versión de Android y los pasos para reproducirla.

---

## English

**Bobak Pro** is an independent Android and Android TV media player with IPTV, Bobitch and BobiTube. Version 1.0.20 improves compatible live IPTV channel changes on phones through player reuse and retains previous Bobitch and BobiTube performance and continuity improvements. Native HD/UHD playback remains dependent on the media source and device. No playlists, media files or subscriptions are included. Use only content you are authorised to access.

- Minimum Android version: 8.0 (API 26).
- Choose **arm64-v8a** for most recent phones and 64-bit Android TV devices, **armeabi-v7a** for 32-bit Android, or **x86/x86_64** for compatible emulators. If unsure, choose the **universal** APK.
- [Download releases](https://github.com/guillermopg89/bobak-pro-releases/releases/latest). Update over the existing installation to keep local data; check the package and signing certificate above.
- Compare each APK's SHA-256 hash with its release's `update.json`.
- Google and Twitch account connections are optional. IPTV lists and credentials, settings, favourites and playback progress are stored on the device; requests go to the selected providers. Voice recognition, local sharing and SponsorBlock are optional features. See the [privacy policy](https://bobak-iptv-privacy.guillermoportabales.workers.dev/) for details.
- Bobak IPTV is a separate Google Play edition. Bobak Pro is not affiliated with Google, YouTube or Twitch.

Performance: see the [benchmark above](#rendimiento-frente-a-otras-aplicaciones) for launch time, PSS memory and frame jank on Android 11. Small internal samples; workloads differ. The December 11 Bobitch results use public builds, not debug builds; Frosty's graphical counters are not comparable.

This repository contains release artifacts, not Bobak's full source code. Third-party sources and notices are provided with the releases.
