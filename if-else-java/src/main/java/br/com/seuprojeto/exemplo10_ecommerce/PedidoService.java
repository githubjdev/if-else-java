package br.com.seuprojeto.exemplo10_ecommerce;

public class PedidoService {

    public String validar(boolean estoque, boolean pagamento, String endereco) {

        if (!estoque) {
            return "Sem estoque";
        } else if (!pagamento) {
            return "Pagamento recusado";
        } else if (endereco == null || endereco.isEmpty()) {
            return "Endereço inválido";
        } else {
            return "Pedido confirmado";
        }
    }
}
