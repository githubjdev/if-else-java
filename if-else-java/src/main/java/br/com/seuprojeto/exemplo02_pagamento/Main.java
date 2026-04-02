package br.com.seuprojeto.exemplo02_pagamento;

public class Main {

    public static void main(String[] args) {

        PagamentoService service = new PagamentoService();

        if (service.processar(500, 600)) {
            System.out.println("Compra aprovada");
        } else {
            System.out.println("Saldo insuficiente");
        }
    }
}
