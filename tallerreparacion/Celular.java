/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tallerreparacion;

/**
 *
 * @author santi
 */
public class Celular extends Equipo {
    
    private boolean cambioPantalla;
    
    public Celular (int folio, String cliente, String modelo, double costoBase, boolean cambioPantalla){
    super(folio, cliente, modelo, costoBase);
    this.cambioPantalla = cambioPantalla;
}
    
    @Override
    public double calcularTotal(){
        double total = costoBase + 200;
                if (cambioPantalla == true) {
                    total = total + 800;
                }
                return total;
    }
    
    @Override
    public String info() {
        String pantallaTexto = cambioPantalla ? "Sí" : "No";
        return "[Celular]" + super.info() + " I Cambio pantalla: " + pantallaTexto;
    }
    
    public boolean isCambioPantalla() {
    return cambioPantalla;
}
   
}
