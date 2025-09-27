package TiendaComputadoras;
import java.io.*;
import java.util.*;

/**
 *
 * @author Salvador
 */
public class ArchivoUtil {
    private static final String FILE_NAME = "datos.txt";

    // Guardar registro
    public static void guardarRegistro(String registro) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(registro);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error al guardar registro: " + e.getMessage());
        }
    }

    // Leer todos los registros
    public static List<String> leerRegistros() {
        List<String> registros = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                registros.add(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer registros: " + e.getMessage());
        }
        return registros;
    }

    // Sobrescribir todos los registros (modificar o eliminar)
    public static void sobrescribirRegistros(List<String> registros) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String reg : registros) {
                bw.write(reg);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al sobrescribir registros: " + e.getMessage());
        }
    }
}
