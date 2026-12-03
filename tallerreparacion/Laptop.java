/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tallerreparacion;

/**
 *
 * @author santi
 */
public class Laptop extends Equipo {
    
    private double costoPieza;
    
    public Laptop(int folio, String cliente, String modelo, double costoBase, double costoPieza){
        super(folio, cliente, modelo, costoBase);
        this.costoPieza = costoPieza;
    }
    
    
    @Override
    public double calcularTotal(){
        double total= costoBase + 350 + costoPieza;
                return total;
    }
    
    @Override
    public String info() {
        return "[LAPTOP]  " + super.info() + " | Pieza: $" + costoPieza;
    }
    
    public double getCostoPieza() {
    return costoPieza;
}
}
