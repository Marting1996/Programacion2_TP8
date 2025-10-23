package parte2;

import java.util.Scanner;

/**
 *
 * @author marti
 */
public class DivisionSegura {
    public static void ejecutar(Scanner scanner){
        
        try {
            System.out.println("Ingrese el dividendo: ");
            int a = scanner.nextInt();
            System.out.println("Ingrese el divisor: ");
            int b = scanner.nextInt();
            
            int resultado = a/b;
            System.out.println("Resultado : " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir por cero");
        }        
    }
}
