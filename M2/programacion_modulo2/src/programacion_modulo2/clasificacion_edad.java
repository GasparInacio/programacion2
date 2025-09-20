/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programacion_modulo2;

import java.util.Scanner;

public class clasificacion_edad {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();

        String etapa;

        if (edad < 12) {
            etapa = "Niño";
        } else if (edad <= 17) {
            etapa = "Adolescente";
        } else if (edad <= 59) {
            etapa = "Adulto";
        } else {
            etapa = "Adulto mayor";
        }

        System.out.println("Eres un " + etapa + ".");

        sc.close();
    }
}
