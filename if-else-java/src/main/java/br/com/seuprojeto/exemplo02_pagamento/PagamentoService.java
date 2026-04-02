package br.com.seuprojeto.exemplo02_pagamento;

public class PagamentoService {

    public boolean processar(double saldo, double valorCompra) {
        return saldo >= valorCompra;
    }
}
