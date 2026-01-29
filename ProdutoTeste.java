package produtosCardapio;

import java.util.Scanner;

public class ProdutoTeste {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // instaciando o objeto:
        Produto produto1 = new Produto();

        produto1.codigo = 100;
        produto1.nome = "Cachorro quente";
        produto1.preco = 1.20;

        // instaciando o objeto:
        Produto produto2 = new Produto();

        produto2.codigo = 101;
        produto2.nome = "Bauru simples";
        produto2.preco = 1.30;

        // instaciando o objeto:
        Produto produto3 = new Produto();

        produto3.codigo = 102;
        produto3.nome = "Bauru com ovo simples";
        produto3.preco = 1.50;

        // instaciando o objeto:
        Produto produto4 = new Produto();

        produto4.codigo = 103;
        produto4.nome = "Hambúrger";
        produto4.preco = 1.20;

        // instaciando o objeto:
        Produto produto5 = new Produto();

        produto5.codigo = 104;
        produto5.nome = "Cheeseburguer";
        produto5.preco = 1.30;

        // instaciando o objeto:
        Produto produto6 = new Produto();

        produto6.codigo = 105;
        produto6.nome = "Refrigerante";
        produto6.preco = 1.00;

        // Prateleira
        Produto[] cardapio = new Produto[6];
        // Apontando pra prateleira
        cardapio[0] = produto1;
        cardapio[1] = produto2;
        cardapio[2] = produto3;
        cardapio[3] = produto4;
        cardapio[4] = produto5;
        cardapio[5] = produto6;

        System.out.println("Nome: " + cardapio[0].nome + "||" + " Código na prateleira: " + cardapio[0].codigo);
        System.out.println("Nome: " + cardapio[1].nome + "||" + " Código na prateleira: " + cardapio[1].codigo);
        System.out.println("Nome: " + cardapio[2].nome + "||" + " Código na prateleira: " + cardapio[2].codigo);
        System.out.println("Nome: " + cardapio[3].nome + "||" + " Código na prateleira: " + cardapio[3].codigo);
        System.out.println("Nome: " + cardapio[4].nome + "||" + " Código na prateleira: " + cardapio[4].codigo);
        System.out.println("Nome: " + cardapio[5].nome + "||" + " Código na prateleira: " + cardapio[5].codigo);

        Produto produtoEscolhido = funcoes.localizarProduto(cardapio); // acessa a minha função e vai no cardapio
        if (produtoEscolhido != null) { // se produto escolhido for diferente de null ele retorna o nome e preço
            System.out.println("Produto " + produtoEscolhido.nome);
            System.out.printf("💰 Preço: R$ %.2f%n", produtoEscolhido.preco);

            System.out.println("Deseja realizar o pedido? (S/N");
            String resposta = input.next();

            if (resposta.equalsIgnoreCase("S")) {

                funcoes.processarPedido(produtoEscolhido);
            } else {
                System.out.println("Pedido cancelado. Voltando ao menu...");
            }

        } else { // se nao mostra produto nao existente
            System.out.println("Produto não existe.");
        }
    }

}
