package br.com.seuprojeto.exemplo08_alerta;

public class AlertaService {

    public String verificar(double temperatura) {

        if (temperatura >= 39) {
            return "CRÍTICO";
        } else if (temperatura >= 37.5) {
            return "FEBRE";
        } else {
            return "NORMAL";
        }
    }
}
