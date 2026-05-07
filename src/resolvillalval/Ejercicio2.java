package resolvillalval;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio2 {

    public static int sumaDiagonalPrincipal(int[][] matriz) {

        int suma = 0;

        for (int i = 0; i < matriz.length; i++) {
            suma += matriz[i][i];
        }

        return suma;
    }

    public static int sumaDiagonalSecundaria(int[][] matriz) {

        int suma = 0;

        for (int i = 0; i < matriz.length; i++) {
            suma += matriz[i][matriz.length - 1 - i];
        }

        return suma;
    }

    public static void ejecutar() {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Ingrese tamaño N de la matriz: ");
        int n = sc.nextInt();

        int[][] matriz = new int[n][n];

        System.out.println("\nMatriz:");

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                matriz[i][j] = random.nextInt(100) + 1;
                System.out.print(matriz[i][j] + "\t");
            }

            System.out.println();
        }

        int sumaPrincipal = sumaDiagonalPrincipal(matriz);
        int sumaSecundaria = sumaDiagonalSecundaria(matriz);

        System.out.println("\nSuma diagonal principal: " + sumaPrincipal);
        System.out.println("Suma diagonal secundaria: " + sumaSecundaria);

        System.out.println("La suma mayor es: "
                + Math.max(sumaPrincipal, sumaSecundaria));
    }
}