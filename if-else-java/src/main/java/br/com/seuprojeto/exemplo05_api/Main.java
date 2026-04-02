package br.com.seuprojeto.exemplo05_api;

public class Main {

    public static void main(String[] args) {

        ApiService service = new ApiService();

        System.out.println(service.validar(true, false));
    }
}
