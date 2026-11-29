/*
 * Exercicio 12 - Mensageria / RabbitMQ / Kafka Simulado:
 * Produz e consome eventos de pedidos finalizados.
 */

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<String> filaMensagens = new LinkedList<>();

        System.out.print("Digite a mensagem do evento a publicar: ");
        String mensagemEvento = sc.nextLine();

        filaMensagens.add(mensagemEvento);
        System.out.println("[Producer] Evento enviado para o topico Kafka/RabbitMQ.");

        String eventoConsumido = filaMensagens.poll();
        System.out.println("[Consumer] Processando evento recebido: " + eventoConsumido);

        sc.close();
    }
}
