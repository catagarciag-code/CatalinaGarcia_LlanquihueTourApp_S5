/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *Subclase de ServicioTuristico especializada en excursiones culturales e históricas.
 * @author Catalina García Santana
 */
public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;
    
    //Constructor
    public ExcursionCultural(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    public ExcursionCultural(String nombre, double duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }
    
    //Getters and setters.
    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }
    
    //toString
    @Override
    public String toString() {
        return super.toString() + " | Categoría: Excursión Cultural | Sitio: " + lugarHistorico;
    }
    
    
    
}
