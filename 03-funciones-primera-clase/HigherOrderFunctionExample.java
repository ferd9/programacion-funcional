import java.util.List;
import java.util.function.Function;         
import java.util.function.Predicate;

public class HigherOrderFunctionExample {

    // ==========================================
    // ❌ EJEMPLO IMPERATIVO POBRE (Rigido)
    // ==========================================
    public static void imprimirPares(List<Integer> numeros) {
        for(Integer num : numeros) {
            if(num % 2 == 0) {  // Lógica de filtrado acoplada a muerte aquí
                System.out.println(num);
            }
        }
    }

    // ==========================================
    // ✅ EJEMPLO DE ORDEN SUPERIOR (Flexible y Dinámico)
    // ==========================================
    
    /**
     * Esta es una "Función de orden superior" porque no le pasamos simplemente datos,
     * sino que pide *un Predicate* (que en Java representa una función condicional que devuelve boolean: True/False).
     */
    public static List<Integer> filtrarNumeros(List<Integer> numeros, Predicate<Integer> condicion) {
        return numeros.stream()
                      .filter(condicion) // Le delegamos nuestra función Predicate embebida a .filter() de los Java Streams
                      .toList();
    }


    public static void main(String[] args) {
        List<Integer> miLista = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // 1. FUNCIONES COMO VARIABLES. Guardamos lógicas en variables (Primera Clase)
        Predicate<Integer> esPar = (n) -> n % 2 == 0;
        Predicate<Integer> esMayorA5 = (n) -> n > 5;
        
        // (Bono: Interface Function para transformar)
        Function<Integer, String> convertirAString = (n) -> "Número: " + n;


        // 2. PASANDO FUNCIONES COMO PARÁMETROS. Mismo método base, diferentes comportamientos.
        System.out.println("Solo Pares: " + filtrarNumeros(miLista, esPar));
        System.out.println("Solo Mayores a 5: " + filtrarNumeros(miLista, esMayorA5));
        
        // Podemos hasta pasar la función "desnuda" sin variable como parámetro directo (Lambda)
        System.out.println("Impares: " + filtrarNumeros(miLista, n -> n % 2 != 0));

    }
}
