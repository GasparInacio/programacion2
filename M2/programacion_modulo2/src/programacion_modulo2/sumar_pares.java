
package programacion_modulo2;

import java.util.Scanner;

public class sumar_pares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;
        int suma = 0;

        // Pedir el primer número
        System.out.print("Ingrese un número (0 para terminar): ");
        numero = sc.nextInt();

        while (numero != 0) {
            if (numero % 2 == 0) {  // Solo sumamos si es par
                suma += numero;
            }

            System.out.print("Ingrese un número (0 para terminar): ");
            numero = sc.nextInt();
        }

        System.out.println("La suma de los números pares es: " + suma);

        sc.close();
    }
}
