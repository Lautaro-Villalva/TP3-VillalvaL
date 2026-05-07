package resolvillalval;

import java.util.Scanner;

public class Ejercicio5 {

    public static String convertirABinario(int decimal) {

        String binario = "";

        while (decimal > 0) {

            int resto = decimal % 2;

            binario = resto + binario;

            decimal = decimal / 2;
        }

        return binario;
    }

    public static void ejecutar() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un numero entero positivo: ");
        int numero = sc.nextInt();

        String resultado = convertirABinario(numero);

        System.out.println("Binario: " + resultado);
    }
}