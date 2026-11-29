/*
 * Exercicio 11 - Dockerfile e Variaveis de Ambiente em Containers:
 * Le variaveis simuladas de container (APP_PORT e DB_HOST).
 */

import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Informe a porta do container (padrao 8080): ");
        int portaContainer = sc.nextInt();

        System.out.println("ENTRYPOINT [\"java\", \"-jar\", \"app.jar\"]");
        System.out.println("Microservico iniciado com sucesso na porta: " + portaContainer);

        sc.close();
    }
}
