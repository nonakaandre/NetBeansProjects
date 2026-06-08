
package dao;

import dados.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.LinkedList;


public class ClienteDAO implements Persistir<Cliente>{
    
    
    @Override
    public boolean salvar(Cliente cli) {
        Connection cn = GestorDeConexao.getConection();
        try {
           if (cli.getId() == -1) {
               PreparedStatement ps = cn.prepareStatement(
                  "INSERT INTO cliente(nome, nascimento, endereco, telefone) " +
                  "VALUES(?,?,?,?);"
               );
               ps.setString(1, cli.getNome());
               ps.setDate(2, java.sql.Date.valueOf(cli.getNascimento()));
               ps.setString(3, cli.getEndereco());
               ps.setString(4, cli.getTelefone());
               ps.execute();
           } else {
               PreparedStatement ps = cn.prepareStatement(
                    "UPDATE cliente SET nome = ?, nascimento = ?, endereco = ?, telefone = ? " +
                    "WHERE id = ?;"
               );
               ps.setString(1, cli.getNome());
               ps.setDate(2, java.sql.Date.valueOf(cli.getNascimento()));
               ps.setString(3, cli.getEndereco());
               ps.setString(4, cli.getTelefone());
               ps.setInt(5, cli.getId());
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
                "DELETE FROM cliente WHERE id = ?; "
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
    public int buscarIDBanco(Cliente cli) {
        Connection cn = GestorDeConexao.getConection();
		try {
			PreparedStatement ps = cn.prepareStatement(
				"SELECT id FROM cliente where nome = ? AND nascimento = ? AND endereco = ? AND telefone = ? " +
				"ORDER BY id DESC; "
			);
			ps.setString(1, cli.getNome());
                        ps.setDate(2, java.sql.Date.valueOf(cli.getNascimento()));
                        ps.setString(3, cli.getEndereco());
                        ps.setString(4, cli.getTelefone());
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				return rs.getInt(1);
			}
		}catch (SQLException e) {
			System.err.println("Erro ao buscar o item.");
		}
		return -1;
    }
    public static LinkedList<Cliente> buscarTodos(){
		LinkedList<Cliente> llc = new LinkedList<>();
		Connection cn = GestorDeConexao.getConection();
		try {
			PreparedStatement ps = cn.prepareStatement(
				"SELECT id, nome, nascimento, endereco, telefone FROM cliente;"
			);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				Cliente cli;
                            cli = new Cliente(rs.getInt(1), rs.getString(2), rs.getDate(3).toLocalDate(), rs.getString(4), rs.getString(5)
                                );
				llc.add(cli);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return llc;
	}
	public static Cliente buscarPorID(int id) {
		Cliente cli = null;
		Connection cn = GestorDeConexao.getConection();
		try {
			PreparedStatement ps = cn.prepareStatement(
				"SELECT id, nome, nascimento, endereco, telefone FROM cliente where id = ?;"
			);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				cli = new Cliente(rs.getInt(1), rs.getString(2),rs.getDate(3).toLocalDate(),rs.getString(4), rs.getString(5)
                                         );
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return cli;
	}

    
    
    
}
