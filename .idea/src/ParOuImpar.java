import java.util.Scanner;

public class ParOuImpar {
    static void main() {
        Scanner sc = new Scanner(System.in);

        int numero;

        System.out.println("Digite um numero: ");
        numero = sc.nextInt();

        if (numero % 2 == 0) {
            System.out.println("O numero is par");
        } else {
            System.out.println("O numero is impar");
        }
    }
}
