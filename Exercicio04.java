/*
 * Exercicio 04 - ResponseEntity Simulado (Padrao REST Controller):
 * Simula retorno de respostas HTTP com status (200 OK ou 404 NOT FOUND).
 */

import java.util.Scanner;

class RespostaHttp<T> {
    private int statusCode;
    private T corpoResposta;

    public RespostaHttp(int status, T corpo) {
        this.statusCode = status;
        this.corpoResposta = corpo;
    }

    public int getStatusCode() { return statusCode; }
    public T getCorpoResposta() { return corpoResposta; }
}

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o ID a pesquisar (1 para encontrar): ");
        int idPesquisa = sc.nextInt();

        RespostaHttp<String> resposta;
        if (idPesquisa == 1) {
            resposta = new RespostaHttp<>(200, "Dados do Usuario: Gabriel (Status: OK)");
        } else {
            resposta = new RespostaHttp<>(404, "Recurso nao encontrado (Status: NOT FOUND)");
        }

        System.out.println("HTTP Status: " + resposta.getStatusCode());
        System.out.println("Body: " + resposta.getCorpoResposta());

        sc.close();
    }
}
