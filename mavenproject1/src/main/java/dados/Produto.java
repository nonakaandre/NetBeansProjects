
package dados;

import java.util.LinkedList;


public class Produto {
    private int id;
    private String nome;
    private String categoria;
    private double preco;
    private int qtdEstoque;
    private boolean ativo;
    private LinkedList<Genero> generos;

    public Produto(String nome, String categoria, double preco, int qtdEstoque) {
        this.id = -1;
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.qtdEstoque = qtdEstoque;
        this.ativo = true;
        this.generos = new LinkedList<>();
    }

    public Produto(int id, String nome, String categoria, double preco, int qtdEstoque, boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.qtdEstoque = qtdEstoque;
        this.ativo = ativo;
        this.generos = new LinkedList<>();
    }

    public void vincularGenero(Genero g) {
        this.generos.add(g);
    }
    
    public void desvincularGenero(Genero g ) {
        this.generos.remove(g);
    }
    
    public boolean diminuirEstoque(int qtdVendida) {
        if (qtdVendida <= 0) {
            System.out.println("Quantidade invalida para venda: " + this.qtdEstoque);
            return false;
        }
        if (qtdVendida > this.qtdEstoque) {
            System.out.println("Estoque insuficiente. Disponivel: " + this.qtdEstoque);
            return false;
        }
        this.qtdEstoque -= qtdVendida;
        return true;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo");
        }
        this.preco = preco;
    }

    public int getQtdEstoque() {
        return qtdEstoque;
    }

    public void setQtdEstoque(int qtdEstoque) {
        if (qtdEstoque < 0) {
            throw new IllegalArgumentException("o estoque não pode ser negativo.ã");
        }
        this.qtdEstoque = qtdEstoque;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    
    
    
    @Override
    public String toString() {
        return this.nome;
    }

   public LinkedList<Genero> getGeneros() {
    return generos;
}
   
    
    
}
