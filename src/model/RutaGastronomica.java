/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *Subclase de ServicioTuristico especializada en rutas gastronómicas.
 * @author Catalina García Santana
 */
public class RutaGastronomica extends ServicioTuristico{
    private int numeroDeParadas;
    
    //Constructor
    public RutaGastronomica(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    public RutaGastronomica(String nombre, double duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;
    }
    
    //Getters and setters.
    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    //toString    
    @Override
    public String toString() {
        return super.toString() + " | Categoría: Ruta Gastronómica | Paradas degustación: " + numeroDeParadas;
    }
    
    
}
