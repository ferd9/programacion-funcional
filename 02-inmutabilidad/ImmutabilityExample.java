public class ImmutabilityExample {

    // ==========================================
    // ❌ EJEMPLO MUTABLE (Estilo POO tradicional)
    // ==========================================
    static class UsuarioMutable {
        private String nombre; // Variable que puede cambiar
        private int edad;

        public UsuarioMutable(String nombre, int edad) {
            this.nombre = nombre;
            this.edad = edad;
        }

        // Setters permiten cambiar (mutar) el objeto internamente
        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getNombre() { return nombre; }
        public int getEdad() { return edad; }
    }

    // ==========================================
    // ✅ EJEMPLO INMUTABLE (Estilo Funcional)
    // ==========================================
    
    // En Java 14+ podemos usar 'records' que son inmutables por defecto.
    // Todas sus variables son "final" detrás de escena. No hay Setters mágicamente.
    record UsuarioInmutable(String nombre, int edad) {
        
        // En lugar de un Setter que mute el original, usamos un método que
        // fabrica o retorna una copia completa con la modificación solicitada
        public UsuarioInmutable cambiarNombre(String nuevoNombre) {
            return new UsuarioInmutable(nuevoNombre, this.edad);
        }

        public UsuarioInmutable cumplirAnios() {
            return new UsuarioInmutable(this.nombre, this.edad + 1);
        }
    }

    public static void main(String[] args) {

        // MUTABLE
        UsuarioMutable userM = new UsuarioMutable("Fernando", 25);
        userM.setNombre("Fer"); // Mutación sorpresa: cualquiera puede cambiar esto en el flujo del código

        // INMUTABLE
        UsuarioInmutable userInM = new UsuarioInmutable("Fernando", 25);
        
        // Para tener un usuario con el nombre cambiado, recojo la nueva copia temporal
        UsuarioInmutable userModificado = userInM.cambiarNombre("Fer");

        // El objeto original userInM quedó intacto y puedes seguir confiando en él para otro proceso.
        System.out.println("Original inmutable: " + userInM.nombre());
        System.out.println("Copia inmutable: " + userModificado.nombre());
    }
}
