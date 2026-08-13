public class CarrinhoDeCompra {

    static final double TAXA_SERVICO_PADRAO = 0.10;

    int quantidadeItens;
    Produto produto;

    void realizarCompra(Double numeroCartao) {
        double valorTotal = cacularValorTotal();

        boolean pagamentoAutorizado = GatewayPagamento
                .autorizarPagamento(numeroCartao, valorTotal);

        if (pagamentoAutorizado) {
            imprimirRecibo(valorTotal);
        }
/*LEMBRAR DE PRIORIZAR SEMPRE QUE PUDER DENTRO DE IF/WHILE/FOR USAR UMA
LINHA CHAMANDO METODOS NO SEU LUGAR PARA FACILITAR SEMPRE QUE POSSIVEL A
LEGIBILIDADE E ORGANIZAÇÃO DEIXANDO SEU METODO PEQUENO E O CODIGO MAIS
EXPRESIVO SEMPRE QUE POSSIVEL, ASSIM FICA MAIS FACIL DE LER E COLOQUE
NOMES B EM DESCRITIVOS DO QUE ESTA SENDO CHAMADO OU FEITO.*/
    }

     static void imprimirRecibo(double valorTotal) {
        System.out.println("RECIBO DE PAGAMENTO");
        System.out.printf("Valor total: R$%.2f\n", valorTotal);
    }

    double cacularValorTotal() {
        double subtotal = calcularSubTotal();
        double taxaServico = calcularTaxaServico(subtotal);
        double valorTotal = subtotal + taxaServico;
        return valorTotal;
    }

    private static double calcularTaxaServico(double subtotal) {
        return subtotal * TAXA_SERVICO_PADRAO;
    }

    double calcularSubTotal() {
        return produto.precoUnitario * quantidadeItens;
    }

}