package br.com.seuprojeto.exemplo06_desconto;

public class Main {

    public static void main(String[] args) {

        DescontoService service = new DescontoService();

        System.out.println(service.calcular(200, true));
    }
}
