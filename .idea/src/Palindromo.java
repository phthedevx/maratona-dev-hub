import java.util.Scanner;

public class Palindromo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite uma palavra: ");
        String palavra = sc.next();
        String invertida = "";
        for (int i = palavra.length() - 1; i >= 0; i--) {
             invertida = invertida + palavra.charAt(i);
        }

        if (palavra.equals(invertida)) {
            System.out.println("sim");
        } else {
            System.out.println("nao");
        }
    }
}