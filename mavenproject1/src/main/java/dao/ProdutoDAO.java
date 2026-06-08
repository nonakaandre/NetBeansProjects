
package dao;

import dados.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.LinkedList;


public class ProdutoDAO implements Persistir<Produto>{

    public boolean salvarGenerosRelacionados(int[] ids, Produto p) {
        Connection cn = GestorDeConexao.getConection();
        try {
            for (int i = 0; i < ids.length; i+=1) {
                PreparedStatement ps = cn.prepareStatement(
                "INSERT INTO produto_genero(id_produto, id_genero) "+
                "VALUES(?,?); "
                );
                ps.setInt(1, p.getId());
                ps.setInt(2, ids[i]);
                ps.execute();
            }
        } catch (Exception e) {
            return false;
        }
        return true;
    }
    @Override
    public boolean salvar(Produto objeto) {
        Connection cn = GestorDeConexao.getConection();
        try {
            if (objeto.getId() == -1) {
                PreparedStatement ps = cn.prepareStatement(
                "INSERT INTO produto (nome, categoria, preco, qtdEstoque, ativo)" +
                        "VALUES(?,?,?,?,?);"
                );
                ps.setString(1, objeto.getNome());
                ps.setString(2, objeto.getCategoria());
                ps.setDouble(3, objeto.getPreco());
                ps.setInt(4, objeto.getQtdEstoque());
                ps.setBoolean(5, objeto.isAtivo());
                ps.execute();
                objeto.setId(this.buscarIDBanco(objeto));
                int idsGeneros[] = new int[objeto.getGeneros().size()];
                for (int i = 0;i < objeto.getGeneros().size();i++) {
                    idsGeneros[i] = objeto.getGeneros().get(i).getId();
                }
                this.salvarGenerosRelacionados(idsGeneros, objeto);
            } else {
                PreparedStatement ps = cn.prepareStatement(
                        "UPDATE produto SET nome = ?, categoria = ?, preco = ?, qtdEstoque = ?, ativo = ? " +
                        "WHERE id = ?;"
                );
                ps.setString(1, objeto.getNome());
                ps.setString(2, objeto.getCategoria());
                ps.setDouble(3, objeto.getPreco());
                ps.setInt(4, objeto.getQtdEstoque());
                ps.setBoolean(5, objeto.isAtivo());
                ps.setInt(6, objeto.getId());
                ps.execute();
            }
        }  catch (SQLIntegrityConstraintViolationException e) {
			System.err.println("Erro de integridade dos dados!");
			return false;
		}catch (SQLException e) {
			System.err.println("Erro ao fazer o insert");
			e.printStackTrace();
			return false;
		}
		return true;
    }

    @Override
    public boolean excluir(int id) {
        Connection cn = GestorDeConexao.getConection();
		PreparedStatement ps;
		try {
			ps = cn.prepareStatement(
				"DELETE FROM produto where id = ?;"
			);
			ps.setInt(1, id);
			ps.execute();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
		return true;
	}

     @Override
    public int buscarIDBanco(Produto objeto) {
       Connection cn = GestorDeConexao.getConection();
            try {
                PreparedStatement ps = cn.prepareStatement(
                    "SELECT id FROM produto where nome = ? and categoria = ? and preco = ? and qtdEstoque = ? and ativo = ? " +
                    "ORDER BY id DESC;"
                );
                ps.setString(1, objeto.getNome());
                ps.setString(2, objeto.getCategoria());
                ps.setDouble(3, objeto.getPreco());
                ps.setInt(4, objeto.getQtdEstoque());
                ps.setBoolean(5, objeto.isAtivo());
                ResultSet rs = ps.executeQuery();
                while(rs.next()) {
                        return rs.getInt(1);
                }
            }catch (SQLException e) {
			System.err.println("Erro ao buscar o item.");
            }
		return -1;
    }


   public static LinkedList<Produto> buscarTodos() {
    LinkedList<Produto> llp = new LinkedList<>();
    Connection cn = GestorDeConexao.getConection();
    try (PreparedStatement ps = cn.prepareStatement(
            "SELECT id, nome, categoria, preco, qtdEstoque, ativo FROM produto")) {
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Produto p = new Produto(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("categoria"),
                rs.getDouble("preco"),
                rs.getInt("qtdEstoque"),
                rs.getBoolean("ativo")
            );
            llp.add(p);
        } 
    } catch (SQLException e) { 
        e.printStackTrace();
    }
    return llp;
}

    public static Produto buscarPorID(int id) {
        Produto p = null;
        Connection cn = GestorDeConexao.getConection();
        try {
            PreparedStatement ps = cn.prepareStatement(
                "SELECT id, nome, categoria, preco, qtdEstoque, ativo FROM produto WHERE id = ?"
            ); 
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                p = new Produto(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("categoria"),
                    rs.getDouble("preco"),
                    rs.getInt("qtdEstoque"),
                    rs.getBoolean("ativo")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }
    
    public static LinkedList<Produto> buscarPorNome(String termo) {
    LinkedList<Produto> llp = new LinkedList<>();
    Connection cn = GestorDeConexao.getConection();
    try {
        PreparedStatement ps = cn.prepareStatement(
            "SELECT id, nome, categoria, preco, qtdEstoque, ativo " +
            "FROM produto WHERE ativo = true AND nome LIKE ? ORDER BY nome;"
        );
        ps.setString(1, "%" + termo + "%");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            llp.add(new Produto(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("categoria"),
                rs.getDouble("preco"),
                rs.getInt("qtdEstoque"),
                rs.getBoolean("ativo")
            ));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return llp;
    }
        public boolean inativar(int id) {
        Connection cn = GestorDeConexao.getConection();
        try {
            PreparedStatement ps = cn.prepareStatement(
                "UPDATE produto SET ativo = false WHERE id = ?;"
            );
            ps.setInt(1, id);
            ps.execute();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

}
