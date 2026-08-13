public class Principal {

    public static void main(String[] args) {
        CarrinhoDeCompra carrinho = new CarrinhoDeCompra();
        //carrinho.adcionarItem("Água", 5, 4 );

        Produto produto = new Produto();
        produto.nome = "Água";
        produto.precoUnitario = 5;

        carrinho.adcionarItem(produto, 4);

/*      produto.alterarStatus(true); e argumentos de flag eles são feios e não é uma
boa prática pois ele complica a assinatura do metodo*/

        produto.ativar();
        produto.desativar();
    }

}
/*O ideal é que metodos não tenham nenhuma argumento para facilitar a legibilidade
* do código, caso seja imprecindivel ou necessario 1,2 ou 3 no máximo. Tomar cuidado
* pois no intelij geralmente ele tem o Inlayhints que ajuda a identificar alguns
* paramentos ou atributos. Mas outras IDE exemplo NetBeans pode não se tão amigavel e algumas coisas
* podem não aparecer automaticamente como o Enum constant declarations e o
* 'new'expresions' no InlayHints.*/