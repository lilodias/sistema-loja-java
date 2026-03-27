package projeto_java;

public class Produto {
    private String nome_p;
    private double preco_p;
    private int quantidade_p;
    private String codigo_p;

    public Produto(String nome_p, double preco_p, int quantidade_p, String codigo_p) {
        this.nome_p = nome_p;
        this.preco_p = preco_p;
        this.quantidade_p = quantidade_p;
        this.codigo_p = codigo_p.toUpperCase();
    }

    public void setNome_p(String nome_p) {
        this.nome_p = nome_p;
    }

    public void setPreco_p(double preco_p) {
        this.preco_p = preco_p;
    }

    public void setQuantidade_p(int quantidade_p) {
        this.quantidade_p = quantidade_p;
    }

    public void setCodigo_p(String codigo_p) {
        this.codigo_p = codigo_p;
    }

    public String getNome_p() {
        return this.nome_p;
    }

    public double getPreco_p() {
        return this.preco_p;
    }

    public int getQuantidade_p() {
        return this.quantidade_p;
    }

    public String getCodigo_p() {
        return this.codigo_p;
    }


    public void mostraProduto() {
        System.out.println("Nome: " + this.nome_p);
        System.out.println("Preço: " + this.preco_p);
        System.out.println("Quantidade: " + this.quantidade_p);
        System.out.println("Código: " + this.codigo_p);
    }
}