/*
 * Exercicio 09 - Tratamento Global de Excecoes (@ControllerAdvice):
 * Mapeia erros de negocio para respostas de erro com codigo e mensagem.
 */

import java.util.Scanner;

class RecursoNaoEncontradoException extends RuntimeException {
    public RecursoNaoEncontradoException(String msg) { super(msg); }
}

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Informe o ID do pedido para buscar: ");
            int id = sc.nextInt();
            if (id <= 0) {
                throw new RecursoNaoEncontradoException("Pedido nao localizado no sistema.");
            }
            System.out.println("Status 200 OK: Pedido #" + id + " encontrado.");
        } catch (RecursoNaoEncontradoException erro) {
            System.out.println("[ControllerAdvice - 404 Not Found]: " + erro.getMessage());
        }

        sc.close();
    }
}
