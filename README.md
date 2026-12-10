# Bobak Pro

<p align="center">
  <img src="docs/banner.png" alt="Bobak Pro" width="320">
</p>

**Reproductor multimedia para Android y Android TV.** IPTV, Bobitch y BobiTube en una sola aplicación.

[Descargar la última versión](https://github.com/guillermopg89/bobak-pro-releases/releases/latest) · [Privacidad](https://bobak-iptv-privacy.guillermoportabales.workers.dev/) · [English](#english)

## Bobak Pro 1.0.17

- IPTV: listas M3U/M3U8, Xtream, canales, cine, series, favoritos y búsqueda.
- Bobitch: exploración de directos y conexión opcional con Twitch.
- BobiTube: vídeos, directos, suscripciones y reproducción nativa HD/UHD cuando la fuente y el dispositivo lo permiten.
- Reproductor con selección de calidad, audio y subtítulos cuando están disponibles.
- Multipantalla, navegación con mando en Android TV y reproducción en segundo plano.

La reproducción a 1080p, 1440p y 2160p se ha verificado en Android y Android TV. No todos los vídeos ni dispositivos admiten estas resoluciones. Las funciones dependientes de servicios externos pueden cambiar o dejar de estar disponibles.

**Bobak no incluye listas, canales, suscripciones ni archivos multimedia.** Utiliza únicamente contenido al que tengas derecho de acceso. Bobak Pro es una aplicación independiente; no está afiliada a YouTube, Google ni Twitch.

## Rendimiento frente a otras aplicaciones

**Pruebas propias en Android 11**, realizadas el 10 de diciembre de 2026. Menor tiempo de arranque, menor memoria y menos fotogramas con retraso son mejores. Los gráficos incluyen también rendimiento gráfico (jank y percentil 95 del tiempo de fotograma).

![Comparativa de BobiTube: arranque, memoria y rendimiento gráfico](docs/bobitube-benchmark.png)

![Comparativa de Bobitch: arranque, memoria y rendimiento gráfico](docs/bobitch-benchmark.png)

| Aplicación | Pruebas | Arranque (ms) | RAM PSS (MiB) | Jank | Fotograma P95 (ms) | GPU P95 (ms) |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| BobiTube | 5 | 323 | 84 | 4.86 % | 16.2 | 13.0 |
| Flow 3.0.5 | 2 | 1465 | 207 | 6.01 % | 17.0 | 16.5 |
| LibreTube 32.1 | 2 | 808 | 148 | 8.84 % | 19.5 | 13.0 |
| NewPipe 0.29.3 | 2 | 769 | 159 | 3.17 % | 14.5 | 13.0 |
| Bobitch | 2 | 332 | 125 | 4.98 % | 14.5 | 14.0 |
| Twitch 32.3.0 | 2 | 694 | 450 | 11.31 % | 24.0 | 13.5 |

**Metodología.** Arranque en frío del proceso (`am start -W`, TotalTime de la actividad inicial, no tiempo hasta reproducir), catálogo visible y seis desplazamientos efectivos. Memoria PSS mediante `dumpsys meminfo`; jank, percentil 95 del tiempo de fotograma y percentil 95 de GPU mediante `dumpsys gfxinfo`. P95 indica el tiempo que no supera el 95 % de los fotogramas; GPU P95 es la métrica de GPU informada por Android. Las medidas corresponden a compilaciones de desarrollo 1.0.15 anteriores a la 1.0.16. Los catálogos, cuentas y diseños difieren; muestras pequeñas, caché, red y temperatura pueden influir. NewPipe obtuvo menos jank que BobiTube. No es una clasificación de todo el mercado ni una auditoría independiente.

[Datos individuales y metodología (JSON)](docs/benchmark-2026-12-10.json).

### Nuevas pruebas de fluidez frente a NewPipe (desarrollo)

![Comparativa de fluidez de BobiTube en desarrollo frente a NewPipe](docs/benchmark-newpipe-qa.png)

Android 11, 10 de diciembre de 2026. **Compilación experimental de BobiTube 1.0.17; estas mejoras aún no están incluidas en la APK pública.** Se realizaron cuatro pruebas adicionales de BobiTube y cuatro comparaciones por aplicación, alternando el orden de arranque. Las ocho pasadas de BobiTube quedaron por debajo del 2 % de jank.

| Indicador | BobiTube (desarrollo) | NewPipe 0.29.3 |
| --- | ---: | ---: |
| Arranque medio | 354 ms | 619 ms |
| RAM PSS media | 94 MiB | 156 MiB |
| Retrasos gráficos | 1,64 % | 3,59 % |
| Fotograma P95 | 12,5 ms | 15 ms |
| GPU P95 | 12,75 ms | 13 ms |

Medias de las cuatro pruebas alternadas de cada aplicación; los P95 son medias de los percentiles informados por Android en cada pasada, no percentiles agrupados. Se conservó la caché de disco y se reinició el proceso. Seis desplazamientos por pasada. Los catálogos y diseños difieren. [Datos completos, incluidas las pasadas previas menos favorables y las ocho pruebas de BobiTube](docs/benchmark-newpipe-qa.json).

## Capturas

<p align="center">
  <img src="docs/mobile-demo.jpg" alt="Bobak Pro en móvil con una lista de demostración" width="240">
  <img src="docs/tv-demo.jpg" alt="Bobak Pro en Android TV con una lista de demostración" width="480">
</p>

Capturas de pruebas anteriores a la 1.0, del 7 de diciembre de 2026. Solo se muestra contenido de demostración: *Big Buck Bunny* © 2008 Blender Foundation, [CC BY 3.0](https://creativecommons.org/licenses/by/3.0/), [proyecto original](https://www.bigbuckbunny.org/). La interfaz puede variar con las actualizaciones.

## Qué APK instalar

Requisito mínimo: Android 8.0 (API 26). En Android TV, la arquitectura del sistema puede ser de 32 bits aunque el procesador sea de 64 bits.

| APK 1.0.17 | Dispositivo |
| --- | --- |
| [arm64-v8a](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.17/Bobak-Pro-1.0.17-arm64-v8a.apk) | La mayoría de móviles Android actuales; Android TV de 64 bits. |
| [armeabi-v7a](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.17/Bobak-Pro-1.0.17-armeabi-v7a.apk) | Android de 32 bits; muchas televisiones y TV Box. |
| [x86_64](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.17/Bobak-Pro-1.0.17-x86_64.apk) | Emuladores o dispositivos Android x86 de 64 bits. |
| [x86](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.17/Bobak-Pro-1.0.17-x86.apk) | Emuladores o dispositivos Android x86 de 32 bits. |
| [universal](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.17/Bobak-Pro-1.0.17-universal.apk) | Si no conoces la arquitectura. Mayor tamaño de descarga. |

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

Identificador de Bobak Pro: `com.iptv.salon`. Versión 1.0.17: código interno 302.

Huella SHA-256 del certificado de firma de los APK de **Bobak Pro 1.0.17**:

```text
C8:41:5B:C1:D9:39:DF:BC:F5:E2:02:2C:48:74:49:5A:
09:DE:A1:1D:CC:97:23:2B:28:15:45:BE:15:91:02:F9
```

Esta huella corresponde al certificado utilizado en los APK de este repositorio, no al de Google Play. La versión 1.0.17 conserva el certificado de desarrollo utilizado en las versiones anteriores para permitir actualizaciones sin desinstalar. No implica una auditoría de seguridad ni una certificación de terceros.

Con Android SDK Build Tools:

```sh
apksigner verify --print-certs Bobak-Pro-1.0.17-arm64-v8a.apk
```

Compara el SHA-256 del archivo con el publicado en [update.json de la 1.0.17](https://github.com/guillermopg89/bobak-pro-releases/releases/download/v1.0.17/update.json).

```powershell
Get-FileHash .\Bobak-Pro-1.0.17-arm64-v8a.apk -Algorithm SHA256
```

```sh
sha256sum Bobak-Pro-1.0.17-arm64-v8a.apk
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

**Bobak Pro** is an independent Android and Android TV media player with IPTV, Bobitch and BobiTube. Version 1.0.17 improves native HD/UHD playback in BobiTube when the media source and device support it. No playlists, media files or subscriptions are included. Use only content you are authorised to access.

- Minimum Android version: 8.0 (API 26).
- Choose **arm64-v8a** for most recent phones and 64-bit Android TV devices, **armeabi-v7a** for 32-bit Android, or **x86/x86_64** for compatible emulators. If unsure, choose the **universal** APK.
- [Download releases](https://github.com/guillermopg89/bobak-pro-releases/releases/latest). Update over the existing installation to keep local data; check the package and signing certificate above.
- Compare each APK's SHA-256 hash with its release's `update.json`.
- Google and Twitch account connections are optional. IPTV lists and credentials, settings, favourites and playback progress are stored on the device; requests go to the selected providers. Voice recognition, local sharing and SponsorBlock are optional features. See the [privacy policy](https://bobak-iptv-privacy.guillermoportabales.workers.dev/) for details.
- Bobak IPTV is a separate Google Play edition. Bobak Pro is not affiliated with Google, YouTube or Twitch.

Performance: see the [benchmark above](#rendimiento-frente-a-otras-aplicaciones) for launch time, PSS memory and frame jank on Android 11. Small, internal samples from development builds; workloads differ, and NewPipe had lower jank than BobiTube.

This repository contains release artifacts, not Bobak's full source code. Third-party sources and notices are provided with the releases.
