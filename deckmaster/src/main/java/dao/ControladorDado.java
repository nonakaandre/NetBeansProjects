package dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class ControladorDado {
    private Connection cnn;

    public ControladorDado() {
        this.cnn = GestorDeConexao.getConection();
    }
    public static void criarTabela() {
        String sql = """
                CREATE TABLE IF NOT EXISTS produtos (
                    id        INT AUTO_INCREMENT PRIMARY KEY,
                    qtdDisp   INT,
                    nome      VARCHAR(100)   NOT NULL,
                    preco     DECIMAL(10, 2) NOT NULL,
                    faces     INT,
                    descricao TEXT
                );
                """;

        try (Statement stmt = GestorDeConexao.getConection().createStatement()) {
            stmt.execute(sql);
            System.out.println("Tabela criada (ou já existia).");
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela: " + e.getMessage());
        }
    }


}