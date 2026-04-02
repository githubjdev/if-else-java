package br.com.seuprojeto.exemplo08_alerta;

public class Main {

    public static void main(String[] args) {

        AlertaService service = new AlertaService();

        System.out.println(service.verificar(38));
    }
}
