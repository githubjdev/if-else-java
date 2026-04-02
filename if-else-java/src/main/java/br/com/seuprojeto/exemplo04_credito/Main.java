package br.com.seuprojeto.exemplo04_credito;

public class Main {

    public static void main(String[] args) {

        CreditoService service = new CreditoService();

        System.out.println(service.avaliar(650));
    }
}
