package resolvillalval;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Ejercicio4 {

    public static long calcularDias(LocalDate fecha1, LocalDate fecha2) {

        return ChronoUnit.DAYS.between(fecha1, fecha2);
    }

    public static void ejecutar() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese primera fecha (AAAA-MM-DD): ");
        LocalDate fecha1 = LocalDate.parse(sc.next());

        System.out.print("Ingrese segunda fecha (AAAA-MM-DD): ");
        LocalDate fecha2 = LocalDate.parse(sc.next());

        if (fecha1.isBefore(fecha2)) {

            long dias = calcularDias(fecha1, fecha2);

            System.out.println("Cantidad de dias: " + dias);

        } else {

            System.out.println("La primera fecha debe ser anterior.");
        }
    }
}