/*
 * Exercicio 01 - Modelo de Entidade JPA / Dominio:
 * Classe de dominio AlunoEntity com ID, nome, email e metodo formatador.
 */

import java.util.Scanner;

class AlunoEntity {
    private Long id;
    private String nome;
    private String email;

    public AlunoEntity(Long id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return "Aluno [ID=" + id + ", Nome=" + nome + ", Email=" + email + "]";
    }
}

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do aluno: ");
        String nome = sc.nextLine();

        System.out.print("Digite o email: ");
        String email = sc.nextLine();

        AlunoEntity entidade = new AlunoEntity(1L, nome, email);
        System.out.println("Entidade JPA pronta para persistir: " + entidade);

        sc.close();
    }
}
