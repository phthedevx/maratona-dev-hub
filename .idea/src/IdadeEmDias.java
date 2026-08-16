import com.sun.security.jgss.GSSUtil;

import java.sql.SQLOutput;
import java.util.Scanner;

public class IdadeEmDias {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite sua idade (ano): ");
        System.out.println("Digite sua idade (mes): ");
        System.out.println("Digite sua idade (dias): ");
        int idadeAno = sc.nextInt();
        int idadeMes = sc.nextInt();
        int idadeDias = sc.nextInt();

        idadeAno *= 365;
        idadeMes *= 30;

        int idadeEmDias = idadeAno + idadeMes + idadeDias;
        System.out.println("Idade em dias: "+ idadeEmDias);

    }
}
