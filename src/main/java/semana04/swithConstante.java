package semana04;

import java.util.Scanner;

public class swithConstante {

    static final int LUNES = 1, MARTES = 2, MIERCOLES = 3;
    static final int JUEVES = 4, VIERNES = 5, SABADO = 6, DOMINGO = 7;
    static final int INVALIDO = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Día (1-7): ");
        int dia = sc.nextInt();

        // SWITCH MEJORADO con CONSTANTES (SIN literales "en duro")
        String resultado = switch (dia) {
            case LUNES, MARTES, MIERCOLES, JUEVES, VIERNES ->
                "🏢 Día laboral";
            case SABADO, DOMINGO ->
                "🎉 Fin de semana";
            case INVALIDO ->
                "❌ Inválido";
            default ->
                "❓ Día desconocido";
        };

        System.out.println(resultado);
       }
}


