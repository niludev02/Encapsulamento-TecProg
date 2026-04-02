package br.edu.fatecpg.encapsulamento.model;

public class Produto {
 
    private String nome;
    private double preco;
    private int quantidadeEstoque;
 
    public String getNome() {
        return nome;
    }
 
    public double getPreco() {
        return preco;
    }
 
    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }
 
    public void setNome(String nome) {
        this.nome = nome;
    }
 
    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        } else {
            System.out.println("Erro: preco nao pode ser negativo. Valor ignorado.");
        }
    }
 
    public void setQuantidadeEstoque(int quantidadeEstoque) {
        if (quantidadeEstoque >= 0) {
            this.quantidadeEstoque = quantidadeEstoque;
        } else {
            System.out.println("Erro: quantidade nao pode ser negativa. Valor ignorado.");
        }
    }
 
    public void MostrarDados() {
        System.out.println("\n===== Dados do Produto =====");
        System.out.println("Nome            : " + nome);
        System.out.printf ("Preco           : R$ %.2f%n", preco);
        System.out.println("Qtd em estoque  : " + quantidadeEstoque);
    }
}
