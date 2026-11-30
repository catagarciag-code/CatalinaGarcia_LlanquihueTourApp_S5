/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;

/**
 * Clase encargada de gestionar e instanciar los servicios turísticos reales
 * de Llanquihue Tour para la evaluación de la Semana 6.
 *
 * @author Catalina García Santana
 */
public class GestorServicios {

    public void mostrarInstanciasDePrueba() {
        
        // RUTAS GASTRONÓMICAS
        RutaGastronomica ruta1 = new RutaGastronomica("Ruta Gastronomica Llanquihue", 4.0, 5);
        RutaGastronomica ruta2 = new RutaGastronomica("Ruta Tradicional Frutillar, Llanquihue y Puerto Octay", 3.5, 4);

        // PASEOS LACUSTRES
        PaseoLacustre paseo1 = new PaseoLacustre("Navegacion Todos los Santos", 3.0, "Catamarán");
        PaseoLacustre paseo2 = new PaseoLacustre("Paseo Lacustre Lago Llanquihue", 2.0, "Lancha de Paseo");

        // EXCURSIONES CULTURALES 
        ExcursionCultural excursion1 = new ExcursionCultural("Teatro del Lago en Frutillar", 2.5, "Teatro del Lago");
        ExcursionCultural excursion2 = new ExcursionCultural("Excursion Cultural Frutillar", 3.0, "Museo Colonial Alemán");

        // Impresión en consola
        System.out.println("==========================================================================");
        System.out.println("          SISTEMA DE GESTION LLANQUIHUE TOUR - SERVICIOS TURISTICOS  ");
        System.out.println("==========================================================================\n");

        System.out.println("--- RUTAS GASTRONOMICAS ---");
        System.out.println(ruta1);
        System.out.println(ruta2);

        System.out.println("\n--- PASEOS LACUSTRES ---");
        System.out.println(paseo1);
        System.out.println(paseo2);

        System.out.println("\n--- EXCURSIONES CULTURALES ---");
        System.out.println(excursion1);
        System.out.println(excursion2);
    }
}
