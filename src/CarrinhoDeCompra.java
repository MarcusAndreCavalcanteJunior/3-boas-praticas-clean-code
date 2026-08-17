import java.util.Objects;

public class CarrinhoDeCompra {

Produto produto;
int quantidadeItems;

    void adcionarItem (String nomeProduto, double precoUnitario, int quantidade) {
        // TODO implementar
    }
//O metodo abaixo usando a sobrecarga de metodo
    void adcionarItem (Produto produto, int quantidade){
        /*Essa Objects abaixo ele vai ensinar mais para frente no cursona parte de
tratamento de exeções. Estamos usando o null no produto do main só por motivos de estudo
como exemplo de não usar o null como argumento ou paramtro creio que o pro f essor se
confundiu.*/
        Objects.requireNonNull(produto, "Produto deve ser informado");
/*Agora outro exemplo diferente de throw */

        if (quantidade <= 0){
            throw new IllegalArgumentException("Quantidade deve ser maior que 0");
        }
            System.out.printf("Produto: %s%n", produto.nome);
             // TODO implementar

    }

    void gerarPedido (Endereco enderecoEntrega) {
        /*Protegemos o endereçode entrega para que ele não seja nulo, sendo assim
* uma boa pratica fazer a validação dos argumentos nesses casos.*/
        Objects.requireNonNull(enderecoEntrega, "Endereço de entrega deve ser informado");
        criarNovoPedido (enderecoEntrega);
    }
/*Só use o metodo abaixo se nenhuma classe for usar ele, e ele for somento um
metodo especifico da classe.*/
    void gerarPedido () {

        criarNovoPedido( null );
    }
/* metodo interno, não pode ser chamado por fora. E sendo assim fica mais facil
de enxergar pois ele está na sua vista e mais facil de controlar.
Professor falou que vamos estudar sobre private em breve.*/
    private void criarNovoPedido (Endereco enderecoEntrega) {
        // TODO implementar aqui
    }
}