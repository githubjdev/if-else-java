package br.com.seuprojeto.exemplo06_desconto;

public class DescontoService {

    public double calcular(double valor, boolean vip) {

        if (vip) {
            return valor * 0.8;
        } else {
            return valor * 0.95;
        }
    }
}
