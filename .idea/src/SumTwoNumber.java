import java.util.Scanner;

public class SumTwoNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero para a soma : ");
        int a = sc.nextInt();
        System.out.println("Digite outro numero para a soma : ");
        int b = sc.nextInt();

        int soma = a + b;
        System.out.println("Soma: " + soma);
    }
}
