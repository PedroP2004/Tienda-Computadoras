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
public class Producto {
    private int id;
    private String marca;
    private String modelo;
    private double precio;
    private int stock;

    public Producto() {}

    public Producto(int id, String marca, String modelo, double precio, int stock) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public void mostrarInfo() {
        System.out.println("ID: " + id + " | Marca: " + marca + " | Modelo: " + modelo + 
                           " | Precio: $" + precio + " | Stock: " + stock);
    }

    @Override
    public String toString() {
        return id + "," + marca + "," + modelo + "," + precio + "," + stock;
    }
}

