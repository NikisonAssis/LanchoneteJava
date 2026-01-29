package produtosCardapio;

// Considere que a cada execução somente será calculado um item.

import java.util.Scanner;

public class funcoes {

    public static Produto localizarProduto(Produto[] lista) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o código do pedido: "); // Aqui vamos capturar o que o usuario vai esvcrever
        int codigoBuscado = input.nextInt(); // vai armazenar nesta variavel codigoBuscado

        for (int i = 0; i < lista.length; i++) { // aqui ele vai percorrer o meu array
            if (lista[i] != null && lista[i].codigo == codigoBuscado) { // aqui ele vai fazer a condição. se lista
                                                                        // diferente de null e codigo da lista igual
                                                                        // codigo busca

                return lista[i]; // ele retorna a lista
            }
        }
        return null; // se nao retorna nulo.
    }

    public static void processarPedido(Produto pSelecionado) {

        System.out.println("Processando: " + pSelecionado.nome);

    }

}
