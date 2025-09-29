/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestiondedatos;

import java.text.DecimalFormat;
import java.util.Scanner;

/**
 *
 * @author amqm2
 */
public class GestionDeDatos {
    
    // datos
    
    
    static final String nombreTeatro = "Teatro Moro";
    static final String[] ubicaciones = {"VIP", "Platea", "Balcon"};
    static final double[] precioBase = {15000, 10000, 5000};
    

    // arreglos
    
    
    static final int maximoVentas = 100;
    static int[] ids = new int[maximoVentas];
    static String[] ubicacion = new String[maximoVentas];
    static double[] costosBase = new double[maximoVentas];
    static double[] descuentos = new double[maximoVentas];
    static double[] costosFinales = new double[maximoVentas];

    static int contadorVentas = 0;  
    static double ingresosTotales = 0;

    static Scanner tc = new Scanner(System.in);

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
         int opcion;
        do {
            System.out.println("Teatro Moro");
            System.out.println("1) Vender entrada");
            System.out.println("2) Resumen de ventas");
            System.out.println("3) Boleta");
            System.out.println("4) Ingresos totales");
            System.out.println("5) Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = tc.nextInt();

            switch (opcion) {
                case 1:
                    venderEntrada();
                    break;
                case 2:
                    mostrarResumenVentas();
                    break;
                case 3:
                    generarBoleta();
                    break;
                case 4:
                    mostrarIngresosTotales();
                    break;
                case 5:
                    System.out.println("Gracias por su compra :)");
                    break;
                default:
                    System.out.println("Opcion invalida, intente nuevamente");
            }
        } while (opcion != 5);
    }

    
    
    
    public static void venderEntrada() {
        
        if (contadorVentas >= maximoVentas) {
            System.out.println("No se pueden registrar mas ventas.");
            return;
        }

        System.out.println("Seleccione la ubicacion:");
        
        for (int i = 0; i < ubicaciones.length; i++) {
            System.out.println((i + 1) + ". " + ubicaciones[i] + " - $" + precioBase[i]);
        }
        System.out.print("Opcion: ");
        int opcionUbicacion = tc.nextInt();

        if (opcionUbicacion < 1 || opcionUbicacion > ubicaciones.length) {
            
            System.out.println("Ubicacion invalida.");
            return;
        }

        double precioBas = precioBase[opcionUbicacion - 1];

        
        
        
        System.out.print("Es estudiante? (s/n): ");
        char esEstudiante = tc.next().toLowerCase().charAt(0);

        System.out.print("Es persona de tercera edad? (s/n): ");
        char esTerceraEdad = tc.next().toLowerCase().charAt(0);

        double descuentoAplicado = 0;
        if (esEstudiante == 's') {
            descuentoAplicado = 0.10; // 10%
        } else if (esTerceraEdad == 's') {
            descuentoAplicado = 0.15; // 15%
        }

        double costoFinal = precioBas - (precioBas * descuentoAplicado);
        
        

        // arreglos
        
        
        
        ids[contadorVentas] = contadorVentas + 1;
        ubicaciones[contadorVentas] = ubicaciones[opcionUbicacion - 1];
        costosBase[contadorVentas] = precioBas;
        descuentos[contadorVentas] = descuentoAplicado * 100; // guardo en %
        costosFinales[contadorVentas] = costoFinal;

        contadorVentas++;
        ingresosTotales += costoFinal;

        System.out.println("Venta registrada. ID: " + contadorVentas);
        System.out.println("Costo final: $" + costoFinal);
    }

   
    
    //ventas
    
    
    public static void mostrarResumenVentas() {
        if (contadorVentas == 0) {
            System.out.println("No hay ventas registradas");
            return;
        }

        System.out.println("Resumen de Ventas");
        for (int i = 0; i < contadorVentas; i++) {
            
            System.out.println("Venta " + ids[i] + ": Ubicacion=" + ubicaciones[i] +
                    ", Base=$" + costosBase[i] +
                    ", Descuento=" + descuentos[i] + "%" +
                    ", Final=$" + costosFinales[i]);
        }
    }

    
    
   //boleta  
    
    
    public static void generarBoleta() {
        
        
        if (contadorVentas == 0) {
            System.out.println("No hay ventas para generar boleta");
            return;
        }

        int i = contadorVentas - 1;
        System.out.println("        " + nombreTeatro);
        System.out.println("Ubicacion: " + ubicaciones[i]);
        System.out.println("Costo Base: $" + costosBase[i]);
        System.out.println("Descuento Aplicado: " + descuentos[i] + "%");
        System.out.println("Costo Final: $" + costosFinales[i]);
        System.out.println("");
        System.out.println("Gracias por su visita al " + nombreTeatro);
    }


    
    public static void mostrarIngresosTotales() {
        System.out.println("Ingresos Totales: $" + ingresosTotales);
}
}
