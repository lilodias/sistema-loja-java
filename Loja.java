package projeto_java;
import java.util.Scanner;
import java.util.ArrayList;
public class Loja {
    private ArrayList<Produto> listaProduto = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public boolean cadastrarProduto(Produto p) {
        for (int i = 0; i < listaProduto.size(); i++) {
            if (listaProduto.get(i).getCodigo_p().equals(p.getCodigo_p())) {
                return false;
            }
        }
        listaProduto.add(p);
        return true;
    }

    public void listarProdutos() {
        for (int i = 0; i < listaProduto.size(); i++) {
            listaProduto.get(i).mostraProduto();
        }
    }

    public void buscarProduto(String codigo) {
        for (int i = 0; i < listaProduto.size(); i++) {
            if (listaProduto.get(i).getCodigo_p().equals(codigo)) {
                listaProduto.get(i).mostraProduto();
                return;
            }
        }
        System.out.println("Produto não encontrado.");
    }

    public void removerProduto(String codigo) {
        for (int i = 0; i < listaProduto.size(); i++) {
            if (listaProduto.get(i).getCodigo_p().equals(codigo)) {
                listaProduto.remove(i);
                System.out.println("Produto removido com sucesso!");
                return;
            }
        }
        System.out.println("Produto não encontrado.");
    }

    public void editarProduto(String codigo) {
        for (int i = 0; i < listaProduto.size(); i++) {
            if (listaProduto.get(i).getCodigo_p().equals(codigo)) {
                System.out.println("--------------------------------------------------");
                System.out.println("Qual campo você quer editar?");
                System.out.println("1 - Nome");
                System.out.println("2 - Preço");
                System.out.println("3 - Quantidade");
                int opcao = sc.nextInt();
                switch (opcao) {
                    case 1:
                        sc.nextLine();
                        System.out.println("Digite o novo nome:");
                        String nome = sc.nextLine();
                        listaProduto.get(i).setNome_p(nome);
                        System.out.println("Nome atualizado!");
                        break;
                    case 2:
                        System.out.println("Digite o novo preço:");
                        double preco = sc.nextDouble();
                        listaProduto.get(i).setPreco_p(preco);
                        System.out.println("Preço atualizado!");
                        break;
                    case 3:
                        System.out.println("Digite a nova quantidade:");
                        int quantidade = sc.nextInt();
                        listaProduto.get(i).setQuantidade_p(quantidade);
                        System.out.println("Quantidade atualizada!");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                        break;
                }
                return;
            }
        }
        System.out.println("Produto não encontrado.");
    }
}