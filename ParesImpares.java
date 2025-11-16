import java.util.Scanner;

public class ParesImpares {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa la cantidad de números: ");
        int n = sc.nextInt();

        int[] numeros = new int[n];

        for (int i = 0; i < n; i++) {
            numeros[i] = sc.nextInt();
        }

        int contadorPares = 0;
        int contadorImpares = 0;

        for (int i = 0; i < n; i++) {
            if (numeros[i] % 2 == 0) contadorPares++;
            else contadorImpares++;
        }

        int[] pares = new int[contadorPares];
        int[] impares = new int[contadorImpares];

        int p = 0;
        int im = 0;

        for (int i = 0; i < n; i++) {
            if (numeros[i] % 2 == 0) pares[p++] = numeros[i];
            else impares[im++] = numeros[i];
        }

        Ordenador.selectionSort(pares);
        Ordenador.selectionSort(impares);

        System.out.println("Original:");
        Imprimir.mostrar(numeros);

        System.out.println("Pares ordenados:");
        Imprimir.mostrar(pares);

        System.out.println("Impares ordenados:");
        Imprimir.mostrar(impares);

        sc.close();
    }
}
