package parte2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author marti
 */
public class LecturaArchivo {
    public static void ejecutar(String Archivo) {
        try {
            File archivo = new File(Archivo);
                Scanner lector = new Scanner(archivo);
                while(lector.hasNextLine()){
                System.out.println(lector.nextLine());
            }
            lector.close();
        } catch (FileNotFoundException e) {
            System.out.println("El archivo no fue encontrado");
        }
    }
}
