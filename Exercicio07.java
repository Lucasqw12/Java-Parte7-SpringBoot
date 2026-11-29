/*
 * Exercicio 07 - Autenticacao com Token JWT (JSON Web Token Simulado):
 * Gera e valida um token contendo cabecalho, payload em Base64 e assinatura.
 */

import java.util.Base64;
import java.util.Scanner;

class ServicoJwtSimulado {
    public static String gerarToken(String usuario) {
        String payload = "{\"sub\":\"" + usuario + "\",\"role\":\"USER\"}";
        return "header." + Base64.getEncoder().encodeToString(payload.getBytes()) + ".assinatura_secreta";
    }

    public static boolean validarToken(String token) {
        return token != null && token.startsWith("header.") && token.endsWith(".assinatura_secreta");
    }
}

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o usuario para autenticar: ");
        String usuario = sc.nextLine();

        String jwt = ServicoJwtSimulado.gerarToken(usuario);
        System.out.println("Bearer Token JWT: " + jwt);

        boolean tokenValido = ServicoJwtSimulado.validarToken(jwt);
        System.out.println("Token valido para a API? " + tokenValido);

        sc.close();
    }
}
