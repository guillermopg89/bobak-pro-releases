# Bobak · componentes abiertos de la versión 1.0.26

Código propio de Bobak publicado bajo GPL-3.0-or-later (véase LICENSE). Esta primera publicación contiene cinco componentes Java independientes de la versión 1.0.26 (311): selección de calidad multipantalla, estimación conservadora de ancho de banda, coordinación de tareas durante el arranque, gestión de miniaturas visibles y diagnóstico HTTP sin exposición de datos de respuesta. Los rechazos HTTP explícitos no se reintentan automáticamente.

No es el código fuente completo correspondiente al APK, no contiene el extractor ni permite construir la aplicación completa. Las bibliotecas propietarias y las fuentes de terceros requieren una revisión adicional antes de publicar la distribución completa. No se incluyen binarios, credenciales, listas ni claves de firma. Las descargas oficiales y el reproductor instalado no cambian con esta publicación.

## Compilar estos componentes

Con JDK 17, desde este directorio:

```sh
javac -encoding UTF-8 -d build com/iptv/salon/*.java
```

## English

Initial GPL-3.0-or-later release of five independent first-party Java components from Bobak 1.0.26. This is not the complete corresponding application source or a new APK release. Third-party distribution review remains outstanding. The existing official downloads are unchanged.
