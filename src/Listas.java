/*Lista de Compras Interativa,

Crie um programa que simula uma lista de compras. O usuário deve poder adicionar e remover itens da lista por meio de um menu interativo. 
Use um laço while para repetir o menu até o usuário decidir encerrar, e um laço for para exibir todos os itens ao final.
 Estruturas if/else controlam a ação escolhida pelo usuário (por exemplo, opção 1 = adicionar, 2 = remover, 0 = sair). 
 Ao finalizar, mostre todos os itens restantes na lista. Esse exercício reforça o padrão básico de operações CRUD (Create, Read, Update, Delete) em uma lista

Tarefas principais: implementar menu em loop (while), usar for para percorrer a lista ao exibir, validar opções com if/else, permitir incluir e excluir itens.
Funções sugeridas:
adicionarItem() – solicita nome de item e adiciona à lista.
removerItem() – pede índice ou nome de item e remove da lista (verificando se existe).
listarItens() – imprime todos os itens da lista atual.*/

public class Listas {
    private String cor;
    private String tipo;
    private int qtde;

    public Listas(String cor, String tipo, int qtde) {
        this.cor = cor;
        this.tipo = tipo;
        this.qtde = qtde;
    }

    public Listas(String cor, String tipo, int qtde) {
        this.cor = cor;
        this.tipo = tipo;
        this.qtde = qtde;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getQtde() {
        return qtde;
    }

    public void setQtde(int qtde) {
        this.qtde = qtde;
    }   
    @Override  
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tipo: ").append(tipo).append(" - ");
        sb.append("Cor: ").append(cor).append(" - ");
        sb.append("Quantidade: ").append(qtde);
        return sb.toString();
    }

}
