/*
 * Exercicio 10 - Microservicos e Comunicacao REST (WebClient / FeignClient):
 * Simula a chamada de uma API de CEP externa por um microservico de frete.
 */

import java.util.Scanner;

class ServicoCepClient {
    public String buscarEnderecoPorCep(String cep) {
        return "Rua das Flores, Sao Paulo - SP (CEP: " + cep + ")";
    }
}

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ServicoCepClient client = new ServicoCepClient();

        System.out.print("Digite o CEP de destino (8 digitos): ");
        String cepDigitado = sc.nextLine();

        System.out.println("Chamando servico externo via FeignClient/WebClient...");
        String enderecoRetornado = client.buscarEnderecoPorCep(cepDigitado);

        System.out.println("Endereco retornado: " + enderecoRetornado);

        sc.close();
    }
}
