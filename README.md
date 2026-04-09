# 🚀 Introducción a la Programación Funcional

¡Hagamos la programación funcional (PF) fácil de entender! 

La programación funcional es un **paradigma de programación**, es decir, un "estilo" o "forma de pensar" a la hora de escribir código. Al igual que en la Programación Orientada a Objetos (POO) organizamos el código en "Objetos", en la Programación Funcional todo gira en torno a **funciones matemáticas**.

Su objetivo principal es hacer el código más predecible, más fácil de probar y con menos errores.

---

## 🔑 Conceptos Clave (Los Pilares)

### 1. Funciones Puras (Pure Functions) 👼
Es el concepto más importante. Para que una función sea considerada "pura", debe cumplir dos reglas de oro:
* **Misma entrada = Misma salida:** Si le pasas el parámetro `2`, siempre debe devolverte lo mismo (ej. `4`). Su resultado no depende de la hora, de una base de datos ni de una variable global.
* **Sin efectos secundarios (No Side Effects):** La función **solo** calcula un resultado. No altera variables externas, no modifica los parámetros que le pasaste y no interactúa con el mundo exterior (como imprimir en consola o guardar en disco).

> **💡 Regla de oro:** Lo que pasa en una función pura, se queda en la función pura.

### 2. Inmutabilidad (Immutability) 🚫✏️
En el mundo funcional puro, **los datos no se modifican una vez creados**. Las variables son en realidad "constantes".
Si tienes una lista de usuarios y quieres agregar uno nuevo, **no modificas** la lista original. En su lugar, **creas una copia nueva** de la lista que incluye al nuevo usuario.

* **¿Por qué?** Porque si nadie puede modificar los datos por sorpresa, te ahorras muchísimos dolores de cabeza (bugs) intentando averiguar "quién cambió el valor de esta variable".

### 3. Funciones de Primera Clase y de Orden Superior 🥇
En la PF, las funciones son "ciudadanos de primera clase". Esto significa que una función puede ser tratada como cualquier otra variable:
* Puedes guardar funciones dentro de variables.
* **Orden superior:** Puedes pasar funciones como parámetros a otras funciones (como en `map()`, `filter()`).
* Puedes hacer que una función retorne otra función.

---

## ⚖️ Declarativo vs Imperativo

Esto define cómo escribimos el código.

### 🔴 Imperativo (El estilo clásico / POO)
Le dices a la computadora **CÓMO** tiene que hacer el trabajo paso a paso.
*Ejemplo:* "Crea un arreglo vacío. Crea un contador `i = 0`. Mientras `i` sea menor que `5`, agarra el elemento `i`, multiplícalo por 2 y ponlo en el arreglo vacío."

### 🟢 Declarativo (El estilo Funcional)
Le dices a la computadora **QUÉ** quieres hacer, sin importar el paso a paso detallado.
*Ejemplo:* "Toma esta lista y *mapea (map)* cada elemento multiplicándolo por 2."

---

## 🌟 Beneficios: ¿Por qué usarla?

1. **🐛 Menos Bugs:** Al no haber variables que cambian inesperadamente (mutaciones) ni efectos secundarios, el código es extremadamente estable.
2. **🧪 Fácil de Testear (Testing):** Probar funciones puras es un sueño. Solo necesitas enviarle datos de prueba y asegurarte de que retorne lo esperado. No necesitas simular (mockear) bases de datos complejas.
3. **🚀 Facilita la Concurrencia:** Como los datos no cambian (inmutabilidad), puedes tener múltiples hilos (threads) procesando la información al mismo tiempo sin miedo a que colisionen o que uno sobreescriba los datos del otro.

---

## 🛠️ ¿Dónde se usa?
Existen lenguajes puramente funcionales como **Haskell** o **Clojure**. Sin embargo, la gran mayoría de la industria aplica principios de programación funcional en lenguajes populares multiparadigma:

* **JavaScript / TypeScript** (Muy común usar React con enfoques inmutables y hooks).
* **Java** (A partir de Java 8 con Streams y Lambdas).
* **Python**
* **Kotlin** y **Swift**

---

*“La programación orientada a objetos hace que el código se entienda encapsulando las partes móviles. La programación funcional hace que el código se entienda minimizando las partes móviles.”* — Michael Feathers
