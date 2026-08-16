import java.util.Scanner;

public class RemovendoDuplicatas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a quantidade de numeros:");
        int tamanho = sc.nextInt();
        int[] listaNumeros = new int[tamanho];

        System.out.println("Digite os numeros:");
        for (int i = 0; i < tamanho; i++) {
            listaNumeros[i] = sc.nextInt();
        }

        System.out.print("Resultado sem duplicatas: ");
        for (int i = 0; i < tamanho; i++) {
            int numeroDuplicado = 0;
            for (int j = 0; j < i; j++) {
                if (listaNumeros[i] == listaNumeros[j]) {
                    numeroDuplicado = 1;
                    break;
                }
            }

            if (numeroDuplicado == 0) {
                System.out.print(listaNumeros[i]);
            }
        }
    }
}