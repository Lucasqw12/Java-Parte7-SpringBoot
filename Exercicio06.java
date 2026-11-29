/*
 * Exercicio 06 - Seguranca Simulado (Criptografia / Hash com BCrypt):
 * Simula o hash e comparacao de senha do Spring Security BCryptPasswordEncoder.
 */

import java.util.Scanner;

class CodificadorSenhaSimulado {
    public static String codificar(String senhaTextoPlano) {
        return "$2a$10$" + Integer.toHexString(senhaTextoPlano.hashCode());
    }

    public static boolean combinar(String senhaDigitada, String hashArmazenado) {
        return codificar(senhaDigitada).equals(hashArmazenado);
    }
}

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cadastre sua senha: ");
        String senhaCriada = sc.nextLine();

        String hash = CodificadorSenhaSimulado.codificar(senhaCriada);
        System.out.println("Senha criptografada no banco: " + hash);

        System.out.print("Digite a senha para login: ");
        String senhaLogin = sc.nextLine();

        if (CodificadorSenhaSimulado.combinar(senhaLogin, hash)) {
            System.out.println("Spring Security: Autenticacao efetuada com sucesso!");
        } else {
            System.out.println("Spring Security: Senha incorreta.");
        }

        sc.close();
    }
}
