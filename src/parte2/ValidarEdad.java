package parte2;

/**
 *
 * @author marti
 */
public class ValidarEdad {
    public static void verificarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("Edad invalida");
        } else {
            System.out.println("Edad valida: " + edad);
        }
    }
    
    public static void ejecutar() {
        try {
            verificarEdad(25);
            verificarEdad(-1);
        } catch (EdadInvalidaException e) {
            System.out.println("Error capturado" + e.getMessage());
        }
    }
}
