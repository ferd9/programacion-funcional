# Pilar 3: Funciones de Primera Clase (y de Orden Superior) 🥇

En muchos lenguajes (como las versiones antiguas de Java), las variables solo podían guardar datos (primitivos u objetos). Las funciones o métodos estaban inevitablemente pegados a los bloques de las "clases".

La programación funcional toma una ruta opuesta: defiende que **las funciones son solo otra forma de información.**

## 1. Funciones de primera clase
Significa que una función puede vivir en una variable:
`var doblarNumero = (int n) -> n * 2;`

## 2. Funciones de Orden Superior (Higher-order functions)
Si las funciones pueden almacenarse en variables, eso significa que:
* **Puedes pasar parámetros que sean funciones:** En vez de enviarle sólo un número a un método, le mandas toda la lógica empaquetada.
* **Puedes retornar funciones:** Tu método puede procesar algo y devolver otra función recién construida.

Este pilar es lo que da vida al paradigma "Declarativo": En vez de escribir nosotros los *Bucle For* uno por uno, usamos funciones globales de orden superior como `Filter()` o `Map()`, y a esas funciones internamente nosotros nada más les pasamos de parámetro una "mini-función" de lo que debe ocurrir con cada línea (¿Cómo filtrar? ¿Cómo mapear?).

👉 **Revisa el archivo `.java` de esta carpeta para observar cómo usar lambdas y pasar comportamientos como variables.**
