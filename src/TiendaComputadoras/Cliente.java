/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package TiendaComputadoras;

/**
 *
 * @author Salvador
 */
public class Cliente {
    private int idCliente;
    private String nombre;
    private String Computadora;
    private String email;

    public Cliente() {}

    public Cliente(int idCliente, String nombre, String computadora, String email) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.Computadora = computadora;
        this.email = email;
    }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getComputadora() { return Computadora; }
    public void setComputadora(String Computadora) { this.Computadora = Computadora; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return idCliente + "," + nombre + "," + Computadora + "," + email;
    }

    public void mostrarInfo() {
        System.out.println("ID: " + idCliente + " | Nombre: " + nombre + " | Compu: " + Computadora + " | Email: " + email);
    }
}

