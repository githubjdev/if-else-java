package br.com.seuprojeto.exemplo03_frete;

public class Main {

    public static void main(String[] args) {

        FreteService service = new FreteService();

        if (service.temFreteGratis(120)) {
            System.out.println("Frete grátis");
        } else {
            System.out.println("Frete cobrado");
        }
    }
}
