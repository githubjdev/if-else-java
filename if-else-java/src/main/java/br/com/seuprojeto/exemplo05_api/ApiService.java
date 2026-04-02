package br.com.seuprojeto.exemplo05_api;

public class ApiService {

    public String validar(boolean tokenValido, boolean admin) {

        if (tokenValido && admin) {
            return "Acesso total";
        } else if (tokenValido) {
            return "Acesso limitado";
        } else {
            return "Acesso negado";
        }
    }
}
