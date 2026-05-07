package resolvillalval;

import java.util.Scanner;

public class Ejercicio1 {

    public static boolean esPrimo(int n) {

        if (n <= 1) {
            return false;
        }

        for (int i = 2; i < n; i++) {

            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static double promedioPrimos(int[] arreglo) {

        int suma = 0;
        int contador = 0;

        for (int num : arreglo) {

            if (esPrimo(num)) {
                suma += num;
                contador++;
            }
        }

        if (contador == 0) {
            return 0;
        }

        return (double) suma / contador;
    }

    public static void ejecutar() {

        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[10];

        System.out.println("Ingrese 10 numeros:");

        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Numero " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        double promedio = promedioPrimos(numeros);

        System.out.println("Promedio de numeros primos: " + promedio);
    }
}