
package semana04;

import java.util.Scanner;

public class cambiarExpresiones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Grado (E/M/D/S): ");
        char grado = Character.toUpperCase(sc.next().charAt(0));
        
        String mensaje = switch (grado) {
            case 'E', 'M' -> " ✅ Aprobado";
            case 'D' -> " ⚠️  Recuperación";
            case 'S' -> " ❌ Suspendido";
            default -> " ❌ Inválido";
        };
        
        System.out.println(mensaje);
       
    }
}