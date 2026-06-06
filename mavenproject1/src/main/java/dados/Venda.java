package dados;

import java.time.LocalDateTime;
import java.util.LinkedList;

// NÃO CONSEGUI CRIAR TUDO SOZINHO, USEI IA PAR ENTENDER COMO FUNCIONARIA O FLUXO DE CRIAÇÃO

public class Venda {

    private int id;                       
    private Cliente cliente;
    private LocalDateTime dataHora;
    private LinkedList<ItemVenda> itens;
    private String status;                 // "ABERTA" | "FINALIZADA" | "CANCELADA"

    
    public Venda(Cliente cliente) {
        this.id = -1;
        setCliente(cliente);
        this.dataHora = LocalDateTime.now();
        this.itens = new LinkedList<>();
        this.status = "ABERTA";
    }

    
    public Venda(int id, Cliente cliente, LocalDateTime dataHora,
                 LinkedList<ItemVenda> itens, String status) {
        this.id = id;
        setCliente(cliente);
        this.dataHora = dataHora;
        this.itens = (itens != null) ? itens : new LinkedList<>();
        this.status = status;
    }

    
    public void adicionarItem(ItemVenda novoItem) {
        for (ItemVenda item : itens) {
            if (item.getProduto().getId() == novoItem.getProduto().getId()) {
                item.setQuantidade(item.getQuantidade() + novoItem.getQuantidade());
                return;
            }
        }
        itens.add(novoItem);
    }

    public void removerItem(ItemVenda item) {
        itens.remove(item);
    }

    
    public double calcularTotal() {
        double total = 0;
        for (ItemVenda item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    public boolean estaVazia() {
        return itens.isEmpty();
    }

    @Override
    public String toString() {
        return String.format("Venda #%d | Cliente: %s | Total: R$ %.2f | Status: %s",
                id, cliente.getNome(), calcularTotal(), status);
    }

   
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) {
        if (cliente == null) throw new IllegalArgumentException("Cliente não pode ser nulo.");
        this.cliente = cliente;
    }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public LinkedList<ItemVenda> getItens() { return itens; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}