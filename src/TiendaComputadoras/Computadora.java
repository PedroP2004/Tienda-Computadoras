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
public class Computadora extends Producto {
    private int almacenamiento; // GB
    private int ram; // GB
    private String sistemaOperativo;

    public Computadora() {}

    public Computadora(int id, String marca, String modelo, double precio, int stock, 
                    int almacenamiento, int ram, String sistemaOperativo) {
        super(id, marca, modelo, precio, stock);
        this.almacenamiento = almacenamiento;
        this.ram = ram;
        this.sistemaOperativo = sistemaOperativo;
    }

    public int getAlmacenamiento() { return almacenamiento; }
    public void setAlmacenamiento(int almacenamiento) { this.almacenamiento = almacenamiento; }

    public int getRam() { return ram; }
    public void setRam(int ram) { this.ram = ram; }

    public String getSistemaOperativo() { return sistemaOperativo; }
    public void setSistemaOperativo(String sistemaOperativo) { this.sistemaOperativo = sistemaOperativo; }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Almacenamiento: " + almacenamiento + "GB | RAM: " + ram + "GB | SISTEMA OERATIVO: " + sistemaOperativo);
    }

    @Override
    public String toString() {
        return super.toString() + "," + almacenamiento + "," + ram + "," + sistemaOperativo + ",COMPUTADORA";
    }
}
