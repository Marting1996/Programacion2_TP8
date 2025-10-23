package parte2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author marti
 */
public class LecturaSeguraArchivo {
    public static void ejecutar(String archivo) {
        try (BufferedReader reader = new BufferedReader (new FileReader(archivo))){
            String linea;
            while((linea = reader.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo" + e.getMessage());
        }
    }
}
