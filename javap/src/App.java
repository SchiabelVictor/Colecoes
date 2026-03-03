
import java.util.Scanner;

public class App {
    
    public static void main(String[] args) throws Exception {
        
        Scanner sc = new Scanner(System.in);

        MenuProduto menuP = new MenuProduto();
        int opcao;

        do{
            menuP.menu();
            opcao = sc.nextInt();
            menuP.verificaOpcao(opcao);

        }while(opcao != 0);

        sc.close();

    }

    
}
