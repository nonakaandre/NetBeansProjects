package dao; 

// NÃO CONSEGUI CRIAR TUDO SOZINHO, USEI IA PAR ENTENDER COMO FUNCIONARIA O FLUXO DE CRIAÇÃO

import dados.Cliente;
import dados.ItemVenda;
import dados.Produto;
import dados.Venda;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.LinkedList;

public class VendaDAO {

    // -------------------------------------------------------------------------
    // confirmarVenda: operação principal — tudo numa única transação
    // -------------------------------------------------------------------------
    /**
     * Persiste a venda no banco de forma atômica:
     * 1. INSERT em vendas
     * 2. Para cada item: INSERT em itens_venda + UPDATE de estoque em produtos
     * 3. commit() se tudo OK, rollback() se qualquer etapa falhar
     *
     * @return true se a venda foi salva com sucesso, false se houve rollback
     */
    public boolean confirmarVenda(Venda venda) {
        if (venda.estaVazia()) {
            System.err.println("Não é possível confirmar uma venda sem itens.");
            return false;
        }

        Connection cn = GestorDeConexao.getConection();

        try {
            // --- inicia a transação ---
            cn.setAutoCommit(false);

            // PASSO 1: INSERT na tabela vendas
            int idVendaGerado = inserirVenda(cn, venda);
            if (idVendaGerado == -1) {
                cn.rollback();
                return false;
            }
            venda.setId(idVendaGerado);

            // PASSO 2: para cada item — INSERT em itens_venda + UPDATE de estoque
            for (ItemVenda item : venda.getItens()) {
                item.setIdVenda(idVendaGerado);

                // 2a. verifica estoque antes de qualquer escrita
                if (!estoqueDisponivel(cn, item.getProduto().getId(), item.getQuantidade())) {
                    System.err.println("Estoque insuficiente para: " + item.getProduto().getNome());
                    cn.rollback();
                    return false;
                }

                // 2b. INSERT em itens_venda
                boolean itemSalvo = inserirItemVenda(cn, item);
                if (!itemSalvo) {
                    cn.rollback();
                    return false;
                }

                // 2c. UPDATE de estoque em produtos
                boolean estoqueBaixado = baixarEstoque(cn, item.getProduto().getId(), item.getQuantidade());
                if (!estoqueBaixado) {
                    cn.rollback();
                    return false;
                }
            }

            // PASSO 3: tudo OK — confirma no banco
            venda.setStatus("FINALIZADA");
            cn.commit();
            return true;

        } catch (SQLException e) {
            System.err.println("Erro durante a transação de venda. Executando rollback.");
            e.printStackTrace();
            try {
                cn.rollback();
            } catch (SQLException rollbackEx) {
                System.err.println("Erro ao executar rollback.");
                rollbackEx.printStackTrace();
            }
            return false;

        } finally {
            // restaura o comportamento padrão da conexão
            try {
                cn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // -------------------------------------------------------------------------
    // Métodos privados auxiliares da transação
    // -------------------------------------------------------------------------

    /** INSERT em vendas — retorna o id gerado pelo banco ou -1 se falhar */
    private int inserirVenda(Connection cn, Venda venda) throws SQLException {
        PreparedStatement ps = cn.prepareStatement(
            "INSERT INTO vendas (id_cliente, data_hora, valor_total, status) " +
            "VALUES (?, ?, ?, ?);",
            Statement.RETURN_GENERATED_KEYS  // pede o id gerado de volta
        );
        ps.setInt(1, venda.getCliente().getId());
        ps.setTimestamp(2, Timestamp.valueOf(venda.getDataHora()));
        ps.setDouble(3, venda.calcularTotal());
        ps.setString(4, "FINALIZADA");
        ps.executeUpdate();

        ResultSet keys = ps.getGeneratedKeys();
        if (keys.next()) {
            return keys.getInt(1);
        }
        return -1;
    }

    /** INSERT em itens_venda */
    private boolean inserirItemVenda(Connection cn, ItemVenda item) throws SQLException {
        PreparedStatement ps = cn.prepareStatement(
            "INSERT INTO itens_venda (id_venda, id_produto, quantidade, preco_unitario) " +
            "VALUES (?, ?, ?, ?);"
        );
        ps.setInt(1, item.getIdVenda());
        ps.setInt(2, item.getProduto().getId());
        ps.setInt(3, item.getQuantidade());
        ps.setDouble(4, item.getPrecoUnitario());
        return ps.executeUpdate() > 0;
    }

    /** UPDATE de estoque: subtrai a quantidade vendida */
    private boolean baixarEstoque(Connection cn, int idProduto, int quantidade) throws SQLException {
        PreparedStatement ps = cn.prepareStatement(
            "UPDATE produtos SET qtd_estoque = qtd_estoque - ? " +
            "WHERE id = ? AND qtd_estoque >= ?;"
            // a condição qtd_estoque >= ? é uma segunda camada de segurança no banco
        );
        ps.setInt(1, quantidade);
        ps.setInt(2, idProduto);
        ps.setInt(3, quantidade);
        return ps.executeUpdate() > 0;
    }

    /** Verifica se há estoque suficiente antes de iniciar as escritas */
    private boolean estoqueDisponivel(Connection cn, int idProduto, int qtdNecessaria) throws SQLException {
        PreparedStatement ps = cn.prepareStatement(
            "SELECT qtd_estoque FROM produtos WHERE id = ?;"
        );
        ps.setInt(1, idProduto);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt("qtd_estoque") >= qtdNecessaria;
        }
        return false;
    }

    // -------------------------------------------------------------------------
    // buscarTodos: histórico de vendas (sem os itens — só o cabeçalho)
    // -------------------------------------------------------------------------
    public static LinkedList<Venda> buscarTodos() {
        LinkedList<Venda> lista = new LinkedList<>();
        Connection cn = GestorDeConexao.getConection();
        try {
            PreparedStatement ps = cn.prepareStatement(
                "SELECT v.id, v.data_hora, v.valor_total, v.status, " +
                "       c.id AS id_cli, c.nome, c.endereco, c.nascimento, c.telefone " +
                "FROM vendas v " +
                "JOIN cliente c ON v.id_cliente = c.id " +
                "ORDER BY v.data_hora DESC;"
            );
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Cliente cli = new Cliente(
                    rs.getString("nome"),
                    rs.getDate("nascimento").toLocalDate(),
                    rs.getString("endereco"),
                    rs.getString("telefone")
                    
                );
                Venda v = new Venda(
                    rs.getInt("id"),
                    cli,
                    rs.getTimestamp("data_hora").toLocalDateTime(),
                    new LinkedList<>(),
                    rs.getString("status")
                );
                lista.add(v);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // -------------------------------------------------------------------------
    // buscarItensDaVenda: carrega os itens de uma venda específica
    // -------------------------------------------------------------------------
    public static LinkedList<ItemVenda> buscarItensDaVenda(int idVenda) {
        LinkedList<ItemVenda> itens = new LinkedList<>();
        Connection cn = GestorDeConexao.getConection();
        try {
            PreparedStatement ps = cn.prepareStatement(
                "SELECT iv.id, iv.quantidade, iv.preco_unitario, " +
                "       p.id AS id_prod, p.nome, p.colecao, p.categoria, p.preco, p.qtd_estoque, p.ativo " +
                "FROM itens_venda iv " +
                "JOIN produtos p ON iv.id_produto = p.id " +
                "WHERE iv.id_venda = ?;"
            );
            ps.setInt(1, idVenda);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Produto p = new Produto(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("categoria"),
                    rs.getDouble("preco"),
                    rs.getInt("qtd_estoque"),
                    rs.getBoolean("ativo")
                );
                ItemVenda item = new ItemVenda(
                    rs.getInt("id"),
                    idVenda,
                    p,
                    rs.getInt("quantidade"),
                    rs.getDouble("preco_unitario")
                );
                itens.add(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return itens;
    }
}