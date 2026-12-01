# Caso Práctico 4: Validador y Generador de Contraseñas Seguras (TCP)

Servicio cliente-servidor en Java basado en sockets TCP (`ServerSocket` y `Socket`) con intercambio de líneas de texto mediante `BufferedReader` y `PrintWriter`.

## Estructura del proyecto
* `src/ServidorClavesTCP.java`: Servidor TCP que escucha en el puerto `5100` y atiende a un cliente por turno.
* `src/ClienteClavesTCP.java`: Cliente TCP con menú interactivo por consola.

## Protocolo de comunicación
* `EVALUAR <password>`: Devuelve `FUERTE` (longitud >= 8 con mayúscula, minúscula y dígito), `MEDIA` (longitud >= 6) o `DEBIL`.
* `GENERAR <longitud>`: Devuelve una clave aleatoria de entre 8 y 32 caracteres, o `ERROR_PARAMETRO` si el valor no es válido.
* `FIN`: El servidor responde `ADIOS` y cierra la conexión con el cliente actual.

## Ejecución
1. Ejecutar primero `ServidorClavesTCP`.
2. Ejecutar `ClienteClavesTCP` y seleccionar opciones del menú (`1`, `2` o `3`).