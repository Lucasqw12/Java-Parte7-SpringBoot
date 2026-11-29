/*
 * Exercicio 13 - Pipeline CI/CD Simulado:
 * Simula as etapas de build, test e deploy de uma esteira CI/CD.
 */

import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Deseja rodar a esteira de CI/CD para producao? (SIM/NAO): ");
        String confirmacao = sc.next();

        if (confirmacao.equalsIgnoreCase("SIM")) {
            System.out.println("Passo 1: mvn clean package ... [SUCESSO]");
            System.out.println("Passo 2: Executando 42 testes unitarios ... [SUCESSO]");
            System.out.println("Passo 3: Criando imagem Docker ... [SUCESSO]");
            System.out.println("Passo 4: Deploy no cluster Kubernetes ... [CONCLUIDO]");
        } else {
            System.out.println("Execucao da esteira cancelada.");
        }

        sc.close();
    }
}
