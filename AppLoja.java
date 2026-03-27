package projeto_java;
import java.util.Scanner;
public class AppLoja {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int operacao = 1;
        Loja loja = new Loja();
        while (operacao != 0) {
            System.out.println("---------------------------------------------------");
            System.out.println("Digite o número equivalente a operação desejada:");
            System.out.println("1 - Cadastrar Produto");
            System.out.println("2 - Listar Produtos");
            System.out.println("3 - Buscar produto");
            System.out.println("4 - Remover produto");
            System.out.println("5 - Editar produto");
            System.out.println("0 - Sair");
            operacao = sc.nextInt();
            switch (operacao) {
                case 1:
                    sc.nextLine();
                    String nome = "";
                    do {
                        System.out.println("Digite o nome do produto:");
                        nome = sc.nextLine();
                        if (nome.isEmpty()) System.out.println("Nome não pode ser vazio.");
                    } while (nome.isEmpty());
                    double preco = 0;
                    do {
                        System.out.println("Digite o preço do produto:");
                        preco = sc.nextDouble();
                        if (preco <= 0) System.out.println("Preço deve ser maior que zero.");
                    } while (preco <= 0);
                    int quantidade = 0;
                    do {
                        System.out.println("Digite a quantidade do produto:");
                        quantidade = sc.nextInt();
                        if (quantidade <= 0) System.out.println("Quantidade deve ser maior que zero.");
                    } while (quantidade <= 0);
                    sc.nextLine();
                    String codigo = "";
                    do {
                        System.out.println("Digite o código do produto:");
                        codigo = sc.next().toUpperCase();
                        if (codigo.isEmpty()) System.out.println("Código não pode ser vazio.");
                    } while (codigo.isEmpty());
                    Produto p = new Produto(nome, preco, quantidade, codigo);
                    if (loja.cadastrarProduto(p)) {
                        System.out.println("Produto cadastrado com sucesso!");
                    } else {
                        System.out.println("Produto já cadastrado.");
                    }
                    break;
                case 2:
                    loja.listarProdutos();
                    break;
                case 3:
                    System.out.println("Digite o código do produto que deseja buscar:");
                    String codigo_busca = sc.next().toUpperCase();
                    loja.buscarProduto(codigo_busca);
                    break;
                case 4:
                    System.out.println("Digite o código do produto que deseja remover:");
                    String codigo_remover = sc.next().toUpperCase();
                    loja.removerProduto(codigo_remover);
                    break;
                case 5:
                    loja.listarProdutos();
                    System.out.println("Digite o código do produto que deseja editar:");
                    String codigo_editar = sc.next().toUpperCase();
                    loja.editarProduto(codigo_editar);
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        }
    }
}