package br.com.seuprojeto.exemplo07_horario;

public class HorarioService {

    public boolean estaAberto(int hora) {
        return hora >= 8 && hora <= 18;
    }
}
