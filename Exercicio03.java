/*
 * Exercicio 03 - Camada de Servico (@Service) com Regra de Negocio:
 * Valida se um usuario tem idade minima antes de cadastrar na aplicacao.
 */

import java.util.Scanner;

class UsuarioCadastroService {
    public boolean validarIdade(int idade) {
        return idade >= 18;
    }

    public void cadastrar(String nome, int idade) {
        if (validarIdade(idade)) {
            System.out.println("[Service] Usuario " + nome + " cadastrado com sucesso.");
        } else {
            System.out.println("[Service] Cadastro recusado: idade minima e 18 anos.");
        }
    }
}

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UsuarioCadastroService servico = new UsuarioCadastroService();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Idade: ");
        int idade = sc.nextInt();

        servico.cadastrar(nome, idade);

        sc.close();
    }
}
