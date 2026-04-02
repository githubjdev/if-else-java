package br.com.seuprojeto.exemplo09_notas;

public class Main {

    public static void main(String[] args) {

        NotaService service = new NotaService();

        System.out.println(service.classificar(75));
    }
}
