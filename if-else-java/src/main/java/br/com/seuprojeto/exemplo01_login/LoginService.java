package br.com.seuprojeto.exemplo01_login;

public class LoginService {

    public boolean autenticar(String usuario, String senha) {
        return usuario.equals("admin") && senha.equals("123");
    }
}
