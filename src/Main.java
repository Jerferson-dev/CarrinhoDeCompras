//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();

        carrinho.adicionarItem("tv", 900.00,1);
        carrinho.adicionarItem("mouse", 50.00,2);
        carrinho.adicionarItem("teclado",120.00, 1);

        System.out.println("--- Itens iniciais ---");
        carrinho.exibirItens();

        System.out.println("Valor total: " + carrinho.calcularValorTotal());
        System.out.println();

        carrinho.removerItem("mouse");
        carrinho.exibirItens();
        System.out.println("Valor total: " + carrinho.calcularValorTotal());

    }
}