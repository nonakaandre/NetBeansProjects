package dado;

public class ProdutoDado {
    private int id;
    private int qtdDisponivel;
    private String nome;
    private double preco;
    private int faces;
    private String descricao;

    public ProdutoDado(int id, int qtdDisp, String nome, double preco, int faces, String descricao) {
        setQtdDisponivel(qtdDisp);
        setNome(nome);
        setPreco(preco);
        setFaces(faces);
        setDescricao(descricao);
        this.setId(id);
    }

 public String modeloEstoque(){
        String retorno = Integer.toString(this.getQtdDisponivel());
        retorno = retorno + " - " + this.getNome();
     retorno = retorno + " - " + Double.toString(this.getPreco());
     retorno = retorno + " - " + Integer.toString(getFaces());
     retorno = retorno + " - " + this.getDescricao();
     return retorno;
}

    public boolean dimimuirEstoque(int qtdSubtrair) {
        if (qtdSubtrair <= 0) {
            System.out.println("Quantidade invalida!");
            return false;
        }
        if (qtdSubtrair <= getQtdDisponivel()) {
            this.qtdDisponivel -= qtdSubtrair;
            System.out.println("Estoque atualizado. Nova qtd: " + this.qtdDisponivel);
            return true;
        } else {
            System.out.println("Quantidade invalida!" );
        }
        return false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    

    public int getQtdDisponivel() {
        return qtdDisponivel;
    }
    public void setQtdDisponivel(int qtdDisponivel) {
        if (qtdDisponivel < 0 ) throw new NegativeArraySizeException();
        this.qtdDisponivel = qtdDisponivel;
    }

    public String getNome() {
        return nome;
    }
    public void setNome (String nome) {
        this.nome = nome;
    }


    public double getPreco() {
        return preco;
    }
    public void setPreco (double preco) {
        if (preco < 0) throw new NegativeArraySizeException();
        this.preco = preco;
    }
    public int getFaces() {
        return faces;
    }
    public void setFaces(int faces) {
        this.faces = faces;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }


}