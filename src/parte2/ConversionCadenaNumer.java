package parte2;

import java.util.Scanner;

/**
 *
 * @author marti
 */
public class ConversionCadenaNumer {       
        public static void ejecutar(Scanner scanner) {
        try {
            scanner.nextLine(); // limpiar buffer si viene de nextInt()
            System.out.print("Ingrese un número en texto: ");
            String texto = scanner.nextLine();
            int numero = Integer.parseInt(texto);
            System.out.println("Número convertido: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error: El texto ingresado no es un número válido.");
        }
    }
}

