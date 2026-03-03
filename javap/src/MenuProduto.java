import java.util.ArrayList;
import java.util.Scanner;

public class MenuProduto {

    ArrayList<Produto> produtos = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
   

    public void menu (){

        
        System.out.println("---MENU---");
        System.out.println("[1] Adicionar Item ");
        System.out.println("[2] Listar Itens ");
        System.out.println("[3] Remover Item ");
        System.out.println("[4] Exibir Informacoes ");
        System.out.println("[0] Sair");
        
    }
        
    public void verificaOpcao(int opcao){
        switch (opcao) {
            case 1:
                addItem();
                break;
            case 2:
                listItens();
                break;
            case 3:
                removeItem();
                break;
            case 4:
                exibeInfo();
            default:
                break;
        }

    }
    

    public void addItem(){
        System.out.println("Digite o nome do produto: ");
        String nome = sc.nextLine();
        sc.nextLine();
        System.out.println("Digite o Preco");
        double preco = sc.nextDouble();
        sc.nextLine();
        produtos.add(new Produto(nome, preco));
    }

    public void listItens(){
        for(Produto p : produtos){
            System.out.println("ID: " + produtos.indexOf(p));
            System.out.println("Nome: " + p.getNome());
            System.out.println("Valor: " + p.getPreco());
        }
    }

    public void removeItem(){
        for(Produto p : produtos){
            System.out.println("ID: " + produtos.indexOf(p));
        }
        System.out.println("Digite o ID do produto: ");
        int id = sc.nextInt();
        produtos.remove(id);

    }

    public void exibeInfo(){

        for(Produto p : produtos){
            System.out.println("ID: " + produtos.indexOf(p));
        }

        System.out.println("Digite o ID do produto: ");
        int id = sc.nextInt();

        for(Produto p : produtos){
            if(produtos.indexOf(p) == id){
            System.out.println("Nome: " + p.getNome());
            System.out.println("Preco: " + p.getPreco());
        }
    }
}
}
