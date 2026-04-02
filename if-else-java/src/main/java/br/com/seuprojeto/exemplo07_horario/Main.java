package br.com.seuprojeto.exemplo07_horario;

public class Main {

    public static void main(String[] args) {

        HorarioService service = new HorarioService();

        if (service.estaAberto(22)) {
            System.out.println("Aberto");
        } else {
            System.out.println("Fechado");
        }
    }
}
