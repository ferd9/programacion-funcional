# Pilar 1: Funciones Puras 👼

Una **Función Pura** es el componente fundamental de la programación funcional. Se rige por dos reglas matemáticas muy simples pero poderosas:

## 1. Mismos argumentos, mismo resultado (Determinismo)
Si a la función le pasas el argumento `A`, siempre, sin excepción, devolverá el resultado `B`. 
* **Mal (Impuro):** Retornar el día de la semana actual, un número aleatorio, o depender de una variable global que puede cambiar en cualquier momento.
* **Bien (Puro):** Sumar dos números específicos que se pasan por parámetros.

## 2. Sin efectos secundarios (No Side Effects)
Un argumento entra a la función y un resultado sale. ¡Eso es todo! La función **no toca nada más**.
* **Mal (Impuro):** Modificar la base de datos externa, alterar la variable original que recibiste por parámetro, imprimir algo por consola, guardar en un archivo de texto.
* **Bien (Puro):** Tomar los datos que entraron por parámetro, calcular un valor nuevo y retornarlo.

## ¿Por qué esto es genial?
Al saber que una función es pura, puedes usarla con total confianza en cualquier parte de tu código, sabiendo que usarla no va a "romper" otras cosas que dependan de estados globales. Además, ¡escanear este tipo de código visualmente para entenderlo y hacer tests unitarios es extremadamente sencillo!

👉 **Revisa el archivo `.java` de esta carpeta para ver la diferencia en código real.**
