package dados;

public class ItemVenda {
    private int id;
    private int idVenda;
    private Produto produto; //FK para produtos
    private int quantidade;
    private double precoUnitario;

    public ItemVenda(
        int id,
        int idVenda,
        Produto produto,
        int quantidade,
        double precoUnitario
    ) {
        this.id = id;
        this.idVenda = idVenda;
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }
    
    public ItemVenda(Produto produto, int quantidade) {
    this.id = -1;
    this.idVenda = -1;
    this.produto = produto;
    this.quantidade = quantidade;
    this.precoUnitario = produto.getPreco();
    }   
    
    public double getSubtotal() {
        return precoUnitario * quantidade;
    }
    
    @Override
    public String toString() {
        return String.format("%s | Qtd: %d | Unid: R$ %.2f | Subtotal: R$ %.2f", 
                produto.getNome(), quantidade, precoUnitario, getSubtotal());
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdVenda() {
        return idVenda;
    }

    public void setIdVenda(int idVenda) {
        this.idVenda = idVenda;
    }

    public Produto getProduto() {
        return produto;
    }

      public void setProduto(Produto produto) {
        if (produto == null) throw new IllegalArgumentException("Produto não pode ser nulo");
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        this.quantidade = quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }
    
    
    
}
