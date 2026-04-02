package br.com.seuprojeto.exemplo01_login;

public class Main {

    public static void main(String[] args) {

        LoginService service = new LoginService();

        boolean resultado = service.autenticar("admin", "123");

        if (resultado) {
            System.out.println("Login OK");
        } else {
            System.out.println("Credenciais inválidas");
        }
    }
}
