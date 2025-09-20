/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programacion_modulo2;

/**
 *
 * @author Gaspar
 */

import java.util.Scanner;

public class anio_bisiesto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese un año: ");
        int anio = sc.nextInt();
        
        boolean esBisiesto;
        
        if (anio % 4 == 0) {
            if (anio % 100 == 0) {
                esBisiesto = (anio % 400 == 0);
            } else {
                esBisiesto = true;
            }
        } else {
            esBisiesto = false;
        }
        
        if (esBisiesto) {
            System.out.println("El año " + anio + " es bisiesto");
        } else {
            System.out.println("El año " + anio + " no es bisiesto");
        }
        
        sc.close();
    }
}
