/*
 * Exercicio 05 - Bean Validation (Validacao de Formato):
 * Simula validacoes @NotNull, @NotBlank e @Email do Bean Validation / Hibernate Validator.
 */

import java.util.Scanner;

class ClienteForm {
    String nome;
    String email;

    public boolean ehValido() {
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }
        if (email == null || !email.contains("@") || !email.contains(".")) {
            return false;
        }
        return true;
    }
}

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ClienteForm form = new ClienteForm();

        System.out.print("Digite o nome: ");
        form.nome = sc.nextLine();

        System.out.print("Digite o e-mail: ");
        form.email = sc.nextLine();

        if (form.ehValido()) {
            System.out.println("Validacao @Valid: Dados aceitos com sucesso!");
        } else {
            System.out.println("Validacao @Valid: Falha! Verifique nome ou email.");
        }

        sc.close();
    }
}
