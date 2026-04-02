package br.com.seuprojeto.exemplo09_notas;

public class NotaService {

    public String classificar(int nota) {

        if (nota >= 90) return "A";
        else if (nota >= 70) return "B";
        else if (nota >= 50) return "C";
        else return "Reprovado";
    }
}
