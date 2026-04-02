package br.com.seuprojeto.exemplo04_credito;

public class CreditoService {

    public String avaliar(int score) {

        if (score >= 700) {
            return "Aprovado";
        } else if (score >= 500) {
            return "Análise";
        } else {
            return "Negado";
        }
    }
}
