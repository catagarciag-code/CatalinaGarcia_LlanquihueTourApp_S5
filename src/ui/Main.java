/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ui;
import data.GestorServicios;

/**
 *Clase principal que ejecuta el programa y muestra los resultados en consola.
 * @author Catalina García Santana
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        GestorServicios gestor = new GestorServicios();
        gestor.mostrarInstanciasDePrueba();
    }
    
}
