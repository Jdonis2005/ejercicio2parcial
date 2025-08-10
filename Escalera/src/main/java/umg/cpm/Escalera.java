import java.util.Scanner;

public class Escalera {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de niveles (n ≥ 1): ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("Error: El número debe ser mayor o igual a 1.");
            return; // Salir sin ejecutar el patrón
        }

        // Escalera ascendente
        imprimirAscendente(n);

        // Escalera descendente
        imprimirDescendente(n);
    }

    // Procedimiento para escalera ascendente
    public static void imprimirAscendente(int n) {
        for (int i = 1; i <= n; i++) {
            imprimirLinea(i); // usando números
        }
    }

    // Procedimiento para escalera descendente
    public static void imprimirDescendente(int n) {
        for (int i = n - 1; i >= 1; i--) {
            imprimirLinea(i); // usando números
        }
    }

    // Método sobrecargado: imprime línea con números
    public static void imprimirLinea(int nivel) {
        for (int i = 1; i <= nivel; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // Método sobrecargado: imprime línea con un símbolo
    public static void imprimirLinea(int nivel, char simbolo) {
        for (int i = 1; i <= nivel; i++) {
            System.out.print(simbolo + " ");
        }
        System.out.println();
    }
}
