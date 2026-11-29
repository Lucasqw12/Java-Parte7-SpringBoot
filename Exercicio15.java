/*
 * Exercicio 15 - Monitoramento e Health Check (Spring Boot Actuator Simulado):
 * Exibe metricas de integridade do servico: memoria, disco e conexao com banco.
 */

import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Verificar status /actuator/health? (S/N): ");
        String opcao = sc.next();

        if (opcao.equalsIgnoreCase("S")) {
            System.out.println("{\n  \"status\": \"UP\",\n  \"components\": {\n    \"db\": {\"status\": \"UP\"},\n    \"diskSpace\": {\"status\": \"UP\"}\n  }\n}");
        } else {
            System.out.println("Consulta cancelada.");
        }

        sc.close();
    }
}
