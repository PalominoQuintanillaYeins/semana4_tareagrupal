package semana04;

import java.util.Scanner;

public class SwitchConstantes {

    public static final int SUMA = 1;
    public static final int RESTA = 2;
    public static final int MULT = 3;
    public static final int DIV = 4;
    public static final int SALIR = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Opción (1=suma,2=resta,3=mult,4=div,0=salir): ");
        int op = sc.nextInt();

        // SWITCH MEJORADO con CONSTANTES
        String resultado = switch (op) {
            case SUMA ->
                calcular("+", sc);
            case RESTA ->
                calcular("-", sc);
            case MULT ->
                calcular("×", sc);
            case DIV ->
                dividir(sc);
            case SALIR ->
                "👋 Adiós";
            default ->
                "❌ Inválido";
        };

        System.out.println(resultado);
        sc.close();
    }

    private static String calcular(String oper, Scanner sc) {
        System.out.print("a,b: ");
        double a = sc.nextDouble(), b = sc.nextDouble();
        return String.format("✅ %.1f %s %.1f = %.2f", a, oper, b,
                switch (oper) {
            case "+" ->
                a + b;
            case "-" ->
                a - b;
            case "×" ->
                a * b;
            default ->
                0;
        });
    }

    private static String dividir(Scanner sc) {
        System.out.print("a/b: ");
        double a = sc.nextDouble(), b = sc.nextDouble();
        return b == 0 ? "❌ División por 0"
                : String.format("✅ %.1f ÷ %.1f = %.2f", a, b, a / b);
    }
}


