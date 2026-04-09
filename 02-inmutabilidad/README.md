# Pilar 2: Inmutabilidad 🚫✏️

En programación funcional, **los datos no cambian de estado de forma reactiva ni silenciosa**. Cuando creas una estructura de datos (un objeto, una lista, un diccionario), este toma un valor inicial y mantiene ese valor exacto hasta que es destruido por el "Garbage Collector".

## Si no puedo modificar los datos, ¿cómo programo?
¡Devolviendo nuevas copias de los datos modificadas!
Si necesitas cambiar el nombre de un Usuario, no haces un clásico `usuario.setNombre("Fer")`. Lo que haces es construir un **nuevo** objeto Usuario copiando todo del antiguo, pero pasando el nuevo nombre.

## ¿Qué resolvemos con esto?
1. **Confianza absoluta:** Cuando pasas un objeto como parámetro a una función externa, tienes la plena seguridad de que esa otra función no lo va a modificar o dañar sin tu saberlo.
2. **Concurrencia libre de estrés:** Si múltiples componentes del programa (o "hilos/threads") necesitan leer a un usuario a la vez, no hay peligro estructural. ¡Nada va a sobrescribir esos datos mientras otro hilo está intentando procesar algo crítico con ellos!

👉 **Revisa el archivo `.java` de esta carpeta para ver la diferencia en código real, donde veremos los antiguos "Setters" comparados cómo crear copias inmutables.**
