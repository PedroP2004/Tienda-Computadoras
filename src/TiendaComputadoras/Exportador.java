/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package TiendaComputadoras;
/*
 * Clase Exportador
 * Genera un archivo de salida con los datos de productos y clientes
 */
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Exportador {

    private static final String FILE_NAME = "salida.txt";

    // Exportar productos
    public static void exportarProductos(List<Producto> productos) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write("=== LISTA DE PRODUCTOS ===");
            bw.newLine();
            for (Producto p : productos) {
                bw.write(p.toString());
                bw.newLine();
            }
            bw.newLine();
            System.out.println("Productos exportados a " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error al exportar productos: " + e.getMessage());
        }
    }

    // Exportar clientes
    public static void exportarClientes(List<Cliente> clientes) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write("=== LISTA DE CLIENTES ===");
            bw.newLine();
            for (Cliente c : clientes) {
                bw.write(c.toString());
                bw.newLine();
            }
            bw.newLine();
            System.out.println("Clientes exportados a " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error al exportar clientes: " + e.getMessage());
        }
    }

    // Exportar todo (productos y clientes)
    public static void exportarTodo(List<Producto> productos, List<Cliente> clientes) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            bw.write("=== TIENDA DE COMPUTADORAS ===");
            bw.newLine();
            bw.newLine();

            bw.write("=== PRODUCTOS ===");
            bw.newLine();
            for (Producto p : productos) {
                bw.write(p.toString());
                bw.newLine();
            }
            bw.newLine();

            bw.write("=== CLIENTES ===");
            bw.newLine();
            for (Cliente c : clientes) {
                bw.write(c.toString());
                bw.newLine();
            }

            System.out.println("Datos exportados a " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error al exportar todo: " + e.getMessage());
        }
    }
}

