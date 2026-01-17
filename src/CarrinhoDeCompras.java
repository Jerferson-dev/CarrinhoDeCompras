import java.util.ArrayList;
import java.util.List;

public class CarrinhoDeCompras{
    // Atributo: A lista onde guardaremos os itens
    private List <Item> itemList;

    // Meu construtor inicializa a lista vazia quando crio um carrinho
    public CarrinhoDeCompras() {
        this.itemList = new ArrayList<>();
    }

    // Recebo os dados soltos, crio um objeto Item que só vai existir dentro desse metodo e jogo no itemList.
    public void adicionarItem(String nome, double preco, int quantidade){
        Item item = new Item(nome, preco, quantidade);
        this.itemList.add(item);
    }

    public void removerItem(String nome) {
        // Lista auxiliar para guardar os itens que encontrados.
        // Isso é necessário porque não podemos remover itens diretamente
        // da 'itemList' enquanto percorremos ela (dá erro).
        List<Item> itensParaRemover = new ArrayList<>();

        // Percorre cada objeto 'Item' (chamado de 'i') dentro da lista original
        for (Item i : itemList) {
            // Verifica se o nome do item atual (i) é igual ao nome buscado
            if (i.getNome().equalsIgnoreCase(nome)) {
                // Se achou, guarda o OBJETO inteiro na lista de remoção (não removemos agora)
                itensParaRemover.add(i);
            }
        }

        // Agora que terminamos o loop, removemos da lista original todos os itens que guardamos na auxiliar
        itemList.removeAll(itensParaRemover);
    }

    // Crio uma variável acumuladora (soma) que começa em zero.
    // Passeamos por cada item, multiplicamos preço x quantidade e somamos.
    public double calcularValorTotal(){
        double valorTotal = 0d;

        // dentro do laço crio outra variavel para guardar a multipliçao
        // e depois acrescento ao valorTotal
        for (Item i : itemList){
            double valorItem = i.getPreco() * i.getQuantidade();
            valorTotal += valorItem;
        }
        return valorTotal;
    }

    public void exibirItens(){
        if(!itemList.isEmpty()){
            System.out.println(this.itemList);
            }else{
            System.out.println("o carrinho esta vazio");
        }
    }
}





