public class Produto {

    String nome;
    double precoUnitario;
    boolean ativo;

    void alterarStatus(boolean ativo) {
        if (ativo) {
            System.out.printf("Ativando");
        } else {
            System.out.printf("Desativando");
        }

        this.ativo = ativo;
    }

    void ativar() {
        this.ativo = true;
    }
    void desativar() {
        this.ativo = false;
    }

}