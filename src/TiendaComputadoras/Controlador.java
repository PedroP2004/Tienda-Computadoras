/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package TiendaComputadoras;
import java.util.*;
/**
 *
 * @author Salvador
 */
public class Controlador {
    private List<Producto> productos = new ArrayList<>();
    private List<Cliente> clientes = new ArrayList<>();

    public Controlador() {
        cargarDatos();
    }
    // Buscar producto por ID
    public Producto buscarProducto(int id) {
    for (Producto p : productos) {
        if (p.getId() == id) {
            return p;
        }
    }
    return null;
    }

        // Buscar cliente por ID
    public Cliente buscarCliente(int id) {
        for (Cliente c : clientes) {
            if (c.getIdCliente() == id) {
                return c;
            }
        }
        return null;
    }

    // Guardar después de modificar
    public void guardarCambios() {
        guardarTodos();
    }

    // CRUD Productos
    public void agregarProducto(Producto p) {
        productos.add(p);
        ArchivoUtil.guardarRegistro(p.toString());
    }

    public void listarProductos() {
        for (Producto p : productos) {
            p.mostrarInfo();
            System.out.println("---------------");
        }
    }

    public void modificarProducto(int id, Producto nuevo) {
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getId() == id) {
                productos.set(i, nuevo);
                guardarTodos();
                break;
            }
        }
    }

    public void eliminarProducto(int id) {
        productos.removeIf(p -> p.getId() == id);
        guardarTodos();
    }

    private void guardarTodos() {
        List<String> registros = new ArrayList<>();
        for (Producto p : productos) {
            registros.add(p.toString());
        }
        for (Cliente c : clientes) {
            registros.add(c.toString());
        }
        ArchivoUtil.sobrescribirRegistros(registros);
    }

    // CRUD Clientes
    public void agregarCliente(Cliente c) {
        clientes.add(c);
        ArchivoUtil.guardarRegistro(c.toString());
    }

    public void listarClientes() {
        for (Cliente c : clientes) {
            c.mostrarInfo();
            System.out.println("---------------");
        }
    }

    public void modificarCliente(int id, Cliente nuevo) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getIdCliente() == id) {
                clientes.set(i, nuevo);
                guardarTodos();
                break;
            }
        }
    }

    public void eliminarCliente(int id) {
        clientes.removeIf(c -> c.getIdCliente() == id);
        guardarTodos();
    }

    // Cargar datos iniciales del archivo
    private void cargarDatos() {
        List<String> registros = ArchivoUtil.leerRegistros();
        for (String r : registros) {
            String[] datos = r.split(",");
            if (datos[datos.length - 1].equalsIgnoreCase("Computadora")) {
                productos.add(new Computadora(
                    Integer.parseInt(datos[0]), datos[1], datos[2],
                    Double.parseDouble(datos[3]), Integer.parseInt(datos[4]),
                    Integer.parseInt(datos[5]), Integer.parseInt(datos[6]), datos[7]
                ));
            } else if (datos[datos.length - 1].equalsIgnoreCase("Accesorio")) {
                productos.add(new Accesorio(
                    Integer.parseInt(datos[0]), datos[1], datos[2],
                    Double.parseDouble(datos[3]), Integer.parseInt(datos[4]),
                    datos[5], datos[6]
                ));
            } else {
                clientes.add(new Cliente(
                    Integer.parseInt(datos[0]), datos[1], datos[2], datos[3]
                ));
            }
        }
    }
    public List<Producto> getProductos() {
    return productos;
}

public List<Cliente> getClientes() {
    return clientes;
}

}
