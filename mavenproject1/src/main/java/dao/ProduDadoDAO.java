
package dao;

import dado.ProdutoDado;
import dados.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.LinkedList;
import static javax.swing.UIManager.get;

public class ProduDadoDAO implements Persistir<ProdutoDado> {

    @Override
    public boolean salvar(ProdutoDado pd) {
        Connection cn = GestorDeConexao.getConection();
        try {
           if (pd.getId() == -1) {
               PreparedStatement ps = cn.prepareStatement(
                  "INSERT INTO produ_dados (qtdDisp, nome, preco, faces, descricao) " +
                  "VALUES(?,?,?,?,?);"
               );
               ps.setInt(1, pd.getQtdDisponivel());
               ps.setString(2, pd.getNome());
               ps.setDouble(3, pd.getPreco());
               ps.setInt(4, pd.getFaces());
               ps.setString(5, pd.getDescricao());
               ps.execute();
               pd.setId(this.buscarIDBanco(pd));
           } else {
               PreparedStatement ps = cn.prepareStatement(
                    "UPDATE produ_dados SET qtdDisp = ?, nome = ?, preco = ?, faces = ?, descricao = ? " +
                    "WHERE id = ?;"
               );
               ps.setInt(1, pd.getQtdDisponivel());
               ps.setString(2, pd.getNome());
               ps.setDouble(3, pd.getPreco());
               ps.setInt(4, pd.getFaces());
               ps.setString(5, pd.getDescricao());
               ps.setInt(6, pd.getId());
               ps.execute();
           }
        } catch (SQLIntegrityConstraintViolationException e) {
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
                "DELETE FROM produ_dados WHERE id = ?; "
            );
            ps.setInt(1, id);
            ps.execute();
        } catch (SQLException e) {
            // TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
		return true; }

    @Override
    public int buscarIDBanco(ProdutoDado pd) {
       Connection cn = GestorDeConexao.getConection();
		try {
			PreparedStatement ps = cn.prepareStatement(
				"SELECT id FROM produ_dados where qtdDisp = ? AND nome = ? AND preco = ? AND faces = ? AND descricao = ? " +
				"ORDER BY id DESC; "
			);
			ps.setInt(1, pd.getQtdDisponivel());
                        ps.setString(2, pd.getNome());
                        ps.setDouble(3, pd.getPreco());
                        ps.setInt(4, pd.getFaces());
                        ps.setString(5, pd.getDescricao());
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				return rs.getInt(1);
			}
		}catch (SQLException e) {
			System.err.println("Erro ao buscar o item.");
		}
		return -1;
    }
    public static LinkedList<ProdutoDado> buscarTodos(){
		LinkedList<ProdutoDado> llpd = new LinkedList<>();
		Connection cn = GestorDeConexao.getConection();
		try {
			PreparedStatement ps = cn.prepareStatement(
				"SELECT id, qtdDisp, nome, preco, faces, descricao FROM produ_dados;"
			);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				ProdutoDado pd = new ProdutoDado (rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getDouble(4), rs.getInt(5), rs.getString(6));
				llpd.add(pd);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return llpd;
	}
	public static ProdutoDado buscarPorID(int id) {
		ProdutoDado pd = null;
		Connection cn = GestorDeConexao.getConection();
		try {
			PreparedStatement ps = cn.prepareStatement(
				"SELECT id, qtdDisp, nome, preco, faces, descricao FROM produ_dados where id = ?;"
			);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				pd = new ProdutoDado (rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getDouble(4), rs.getInt(5), rs.getString(6));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return pd;
        }

  
}
