package semana04;

import java.util.Scanner;

public class menuOperaciones {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        short opcion;

        System.out.println("\n=== MENÚ DE OPERACIONES ===");
        System.out.println("1. Sumar dos números");
        System.out.println("2. Restar dos números");
        System.out.println("3. Multiplicar dos números");
        System.out.println("4. Dividir dos números");
        System.out.println("5. Potencia (base^exponente)");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción (0-5): ");

        // Leer opción como short
        opcion = sc.nextShort();

               switch (opcion) {
            case 1:
                operacionSuma(sc);
                break;
            case 2:
                operacionResta(sc);
                break;
            case 3:
                operacionMultiplicacion(sc);
                break;
            case 4:
                operacionDivision(sc);
                break;
            case 5:
                operacionPotencia(sc);
                break;
            case 0:
                System.out.println("¡Gracias por usar el programa! Hasta luego.");
                break;
            default:
                System.out.println("❌ Opción no válida. Por favor seleccione una opción del 0 al 5.");
        }
        System.out.println("\nFIN DEL PROGRAMA");
    }

    private static void operacionSuma(Scanner scanner) {
        System.out.print("Ingrese el primer número: ");
        double num1 = scanner.nextDouble();
        System.out.print("Ingrese el segundo número: ");
        double num2 = scanner.nextDouble();
        System.out.printf("Resultado: %.2f + %.2f = %.2f%n", num1, num2, num1 + num2);
    }

    private static void operacionResta(Scanner scanner) {
        System.out.print("Ingrese el primer número: ");
        double num1 = scanner.nextDouble();
        System.out.print("Ingrese el segundo número: ");
        double num2 = scanner.nextDouble();
        System.out.printf("Resultado: %.2f - %.2f = %.2f%n", num1, num2, num1 - num2);
    }

    private static void operacionMultiplicacion(Scanner scanner) {
        System.out.print("Ingrese el primer número: ");
        double num1 = scanner.nextDouble();
        System.out.print("Ingrese el segundo número: ");
        double num2 = scanner.nextDouble();
        System.out.printf("Resultado: %.2f * %.2f = %.2f%n", num1, num2, num1 * num2);
    }

    private static void operacionDivision(Scanner scanner) {
        System.out.print("Ingrese el dividendo: ");
        double num1 = scanner.nextDouble();
        System.out.print("Ingrese el divisor: ");
        double num2 = scanner.nextDouble();

        if (num2 == 0) {
            System.out.println("❌ Error: No se puede dividir por cero.");
        } else {
            System.out.printf("Resultado: %.2f / %.2f = %.2f%n", num1, num2, num1 / num2);
        }
    }

    private static void operacionPotencia(Scanner scanner) {
        System.out.print("Ingrese la base: ");
        double base = scanner.nextDouble();
        System.out.print("Ingrese el exponente: ");
        double exponente = scanner.nextDouble();
        double resultado = Math.pow(base, exponente);
        System.out.printf("Resultado: %.2f^%.0f = %.2f%n", base, exponente, resultado);
    }
}
