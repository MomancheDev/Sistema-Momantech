/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tallerreparacion;

/**
 *
 * @author santi
 */
public abstract class Equipo {
    protected int folio;
    protected String cliente;
    protected String modelo;
    protected double costoBase;
    
    public Equipo(int folio, String cliente, String modelo, double costoBase){
        this.folio = folio;
        this.cliente = cliente;
        this.modelo = modelo;
        this.costoBase = costoBase;
    }
    
    public abstract double calcularTotal();
    
    public String info(){
        return "Folio #" + folio + " | Cliente: " + cliente + " | Modelo: " + modelo + " | Total: $" + calcularTotal();
    }
    
    public int getFolio(){ 
        return folio;
    }
}
