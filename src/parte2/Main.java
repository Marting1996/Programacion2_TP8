package parte2;

import java.util.Scanner;

/**
 *
 * @author marti
 */
public class Main {
    public static final Scanner scanner = new Scanner(System.in);

     public static void main(String[] args) {
         System.out.println("Division segura:");
         DivisionSegura.ejecutar(scanner);
         
         System.out.println("Conversion de cadena a numero");
         ConversionCadenaNumer.ejecutar(scanner);
         
         System.out.println("Lectura de archivo");
         LecturaArchivo.ejecutar("...");
         
         System.out.println("Validacion de edad");
         ValidarEdad.ejecutar();
         
         System.out.println("Try-with-resources");
         LecturaSeguraArchivo.ejecutar("...");
         scanner.close();
     }
}
