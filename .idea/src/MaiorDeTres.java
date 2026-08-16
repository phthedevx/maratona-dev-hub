import java.util.Scanner;

public class MaiorDeTres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, c;

        System.out.println("Digite o primeiro valor: ");
        a = sc.nextInt();
        System.out.println("Digite o segundo valor: ");
        b = sc.nextInt();
        System.out.println("Digite o terceiro valor: ");
        c = sc.nextInt();

        if(a>b && a>c){
            System.out.println("O valor maior is o primeiro "+ a);
        } else if(b>a && b>c){
            System.out.println("O valor maior is o segundo "+ b);
        }  else if(c>a && c>b){
            System.out.println("O valor maior is o terceiro "+ c);
        }
        /*Se for igual fodase */
    }
}
