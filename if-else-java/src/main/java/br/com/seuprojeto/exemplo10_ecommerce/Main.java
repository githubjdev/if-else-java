package br.com.seuprojeto.exemplo10_ecommerce;

public class Main {

    public static void main(String[] args) {

        PedidoService service = new PedidoService();

        System.out.println(service.validar(true, true, "Rua A"));
    }
}
