/*
 * Exercicio 02 - Repositorio Simulado (Spring Data JPA CrudRepository):
 * Interface e implementacao de repositorio para operacoes CRUD basicas.
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class ProdutoDominio {
    Long id;
    String nome;
    double preco;

    public ProdutoDominio(Long id, String nome, double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }
}

class ProdutoRepositorioMemoria {
    private List<ProdutoDominio> banco = new ArrayList<>();

    public ProdutoDominio save(ProdutoDominio produto) {
        banco.add(produto);
        return produto;
    }

    public List<ProdutoDominio> findAll() {
        return banco;
    }
}

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProdutoRepositorioMemoria repo = new ProdutoRepositorioMemoria();

        System.out.print("Nome do produto: ");
        String nome = sc.nextLine();

        System.out.print("Preco: ");
        double preco = sc.nextDouble();

        repo.save(new ProdutoDominio(1L, nome, preco));
        System.out.println("Total no Spring Data simulado: " + repo.findAll().size() + " produto(s).");

        sc.close();
    }
}
