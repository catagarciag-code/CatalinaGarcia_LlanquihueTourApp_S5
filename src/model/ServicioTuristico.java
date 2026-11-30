/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *Superclase que representa un servicio turístico general.
 *Atributos heredables: nombre y duracionHoras.
 * @author Catalina García Santana
 */
public class ServicioTuristico {
    private String nombre;
    private double duracionHoras;
    
    //Constructor
    public ServicioTuristico() {
    }

    public ServicioTuristico(String nombre, double duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    //Getters and setters.
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(double duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    //toString
    @Override
    public String toString() {
        return "Servicio Turistico: " + nombre + " | Duración: " + duracionHoras + " HRS";
    }
    
}
