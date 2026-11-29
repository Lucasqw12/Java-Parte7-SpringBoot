/*
 * Exercicio 14 - Resiliencia e Circuit Breaker Simulado:
 * Simula tentativa de chamada externa com protecao de timeout / fallback.
 */

import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("O servico parceiro esta respondendo? (true/false): ");
        boolean parceiroOnline = sc.nextBoolean();

        if (parceiroOnline) {
            System.out.println("Circuito FECHADO: Requisicao atendida diretamente pela API parceira.");
        } else {
            System.out.println("Circuito ABERTO (Fallback): Servico externo instavel. Retornando dados do cache local.");
        }

        sc.close();
    }
}
