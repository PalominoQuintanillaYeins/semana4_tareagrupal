package semana04;

import java.util.Scanner;

public class SwichMejoradoChar {

    static final int ENE = 1, FEB = 2, MAR = 3, ABR = 4, MAY = 5, JUN = 6;
    static final int JUL = 7, AGO = 8, SET = 9, OCT = 10, NOV = 11, DIC = 12;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número de mes (1-12): ");
        int mes = sc.nextInt();

        String temporada = switch (mes) {
            case JUN, JUL, AGO -> "INVIERNO ❄️";
            case SET, OCT, NOV -> "PRIMAVERA 🌸";
            case DIC, ENE,FEB -> "VERANO ☀️";
            case MAR, ABR, MAY  -> "OTOÑO 🍂";
            default -> "Mes no válido ❌";
        };

        System.out.println("La temporada es: " + temporada);
    }
}