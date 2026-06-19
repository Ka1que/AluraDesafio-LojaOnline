import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        List<Item> listaCompra = new ArrayList<>();
        Double saldo = 100.0;
        int indiceSubMenu = 0;

        // cria a lista de produto e preenche com itens
        List<Item> produtos = new ArrayList<>();
        produtos.add(new Item("pão de forma", 7.5));
        produtos.add(new Item("Queijo Mussarela", 12.0));
        produtos.add(new Item("Mortandela Peça", 55.90));
        produtos.add(new Item("Chiclete", 0.25));

        Collections.sort(produtos);

        //1. comprar
        //2. ver carrinho
        //3. limite do cartão
        //0. Sair
        int indice=1;//indice do que usuario quer fazer

        while(indice != 0){

            // inicia a escolha e atribui o valor que ele desejou
            System.out.printf("""
                    \s
                    saldo atual: %.2f
                   \s
                    //1. comprar
                    //2. ver compras
                    //3. Adicionar saldo
                    //0. Sair
                    \s
                    Digite o numero da opção:
           \s""", saldo);

            indice = scan.nextInt();

            //1 . mostra a lista de itens disponiveis e adiciona
            if(indice == 1 ){
                indiceSubMenu = 1;
                while (indiceSubMenu != 0){

                    int i=1;
                    for (Item item:produtos){
                        System.out.println("         "+ i + " " + item.toString());
                        i++;
                    }

                    System.out.println("digite o numero do produto para comprar ou 0 pra voltar");
                    indiceSubMenu = scan.nextInt();

                    if (indiceSubMenu!= 0){

                        if (produtos.get(indiceSubMenu-1).getValor()<saldo) {
                            listaCompra.add(produtos.get(indiceSubMenu - 1));
                            Collections.sort(listaCompra);

                            saldo = saldo - produtos.get(indiceSubMenu-1).getValor();
                        } else {
                            System.out.println("sem saldo suficiente");
                            indiceSubMenu = 1;
                        }

                    } else if (indiceSubMenu == 0 ) {
                        System.out.println("Produtos sendo comprados: " + listaCompra);
                    }
                }
            }

            // 2. Visualizar os itens comprados

            if (indice == 2 ){
                for (Item item:listaCompra){
                    System.out.println(item.toString());
                }
            }

            // 3. Aumentar saldo
            if (indice == 3 ){
                System.out.println("digite o saldo a ser adicionado: ###.##");
                saldo = saldo + scan.nextDouble();
            }


            //0. finaliza o programa
        }
    }
}
