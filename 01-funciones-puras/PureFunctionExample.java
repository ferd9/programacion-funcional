public class PureFunctionExample {

    // ==========================================
    // ❌ EJEMPLO IMPURO (Malo en Prog. Funcional)
    // ==========================================
    private static int contadorGlobal = 0;

    /**
     * Esta función es IMPURA por dos razones:
     * 1. Modifica un estado que está fuera de la función (efecto secundario).
     * 2. Si le paso (5), de qué valor provenga el resultado depende del valor del contadorGlobal actual.
     */
    public int agregarAlContador(int cantidad) {
        contadorGlobal += cantidad; 
        System.out.println("Se actualizó el contador!"); // El "print" también es un efecto secundario
        return contadorGlobal;
    }


    // ==========================================
    // ✅ EJEMPLO PURO (Correcto en Prog. Funcional)
    // ==========================================

    /**
     * Esta función es PURA porque:
     * 1. No modifica NADA que esté fuera de su bloque de código.
     * 2. Si le paso add(5, 5), SIEMPRE me va a dar 10, hoy, mañana, y en 10 años.
     */
    public int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        PureFunctionExample exam = new PureFunctionExample();
        
        // Uso puro
        System.out.println("Pura: " + exam.add(2, 3)); 

        // Uso impuro (peligroso para la concurrencia y predecibilidad)
        exam.agregarAlContador(5);
    }
}
