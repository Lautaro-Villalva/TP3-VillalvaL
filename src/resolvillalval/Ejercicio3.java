package resolvillalval;

import java.util.Scanner;

public class Ejercicio3 {

    public static double buscarCaracter(String texto, char letra) {

        int contador = 0;

        System.out.println("\nPosiciones encontradas:");

        for (int i = 0; i < texto.length(); i++) {

            if (Character.toLowerCase(texto.charAt(i)) ==
                Character.toLowerCase(letra)) {

                System.out.println("Indice: " + i);
                contador++;
            }
        }

        return ((double) contador / texto.length()) * 100;
    }

    public static void ejecutar() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== EJERCICIO 3");

        System.out.print("Ingrese una cadena de texto: ");
        String texto = sc.nextLine();

        System.out.print("Ingrese un caracter: ");
        char letra = sc.nextLine().charAt(0);

        double porcentaje = buscarCaracter(texto, letra);

        System.out.printf(
            "\nLa letra '%c' representa el %.2f%% del texto\n",
            letra,
            porcentaje
        );
    }
}