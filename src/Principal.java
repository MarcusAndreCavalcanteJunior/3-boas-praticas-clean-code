public class Principal {

    public static void main(String[] args) {
        CarrinhoDeCompra carrinho = new CarrinhoDeCompra();
        //carrinho.adcionarItem("Água", 5, 4 );

        Produto produto = new Produto();
        produto.nome = "Água";
        produto.precoUnitario = 5;

        //carrinho.adcionarItem(null, 4); Só de exemplo de null
        carrinho.adcionarItem(produto, -4);

        Endereco endereco = new Endereco();
        endereco.logradouro = "Rua das Amoras";
        endereco.numero = "1000";
        endereco.bairro = "Centro";
        /*Nunca passar Null como argumento como mostra abaixo pois vc tera de ficar
sempre atento para verificar se algum outro lugar esta chamando null. Crie uma
sobrecarga como farei no metodo gerarPedido a seguir.*/
        carrinho.gerarPedido();

        System.out.println("Pedido gerado");

    }

}
/*Nunca passar Null como argumento */