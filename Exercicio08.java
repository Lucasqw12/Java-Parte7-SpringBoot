/*
 * Exercicio 08 - Configuracao com application.properties / Perfil:
 * Le simuladamente propriedades de ambiente (dev / prod).
 */

import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Informe o perfil de execucao (dev / prod): ");
        String perfil = sc.next().toLowerCase();

        if (perfil.equals("prod")) {
            System.out.println("Conectando em banco MySQL da nuvem (Porta 3306) | Cache ativo.");
        } else {
            System.out.println("Conectando em banco H2 em memoria | Debug logs habilitados.");
        }

        sc.close();
    }
}
