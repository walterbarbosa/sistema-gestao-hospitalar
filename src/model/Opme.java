package model;

public class Opme {
    private int id;
    private String nome;
    private int quantidade;
    private double preco;

    public Opme(int id, String nome, int quantidade, double preco) {
        this.id = id;
        this.nome = nome;
        setQuantidade(quantidade);
        setPreco(preco);
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getPreco() {
        return preco;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
            this.quantidade = quantidade; 
        } 
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
          this.preco = preco;  
        }
    }

    
}
