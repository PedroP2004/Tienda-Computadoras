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
public class Accesorio extends Producto {
    private String tipo;
    private String compatibleCon;

    public Accesorio() {}

    public Accesorio(int id, String marca, String modelo, double precio, int stock, 
                     String tipo, String compatibleCon) {
        super(id, marca, modelo, precio, stock);
        this.tipo = tipo;
        this.compatibleCon = compatibleCon;
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getCompatibleCon() { return compatibleCon; }
    public void setCompatibleCon(String compatibleCon) { this.compatibleCon = compatibleCon; }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tipo: " + tipo + " | Compatible con: " + compatibleCon);
    }

    @Override
    public String toString() {
        return super.toString() + "," + tipo + "," + compatibleCon + ",Accesorio";
    }
}

