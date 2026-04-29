package br.com.imobiliaria.Daos;

import br.com.imobiliaria.conexaoPostgress.ConectaPostgress;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteDao {
    private final ConectaPostgress conexao;

    public ClienteDao(ConectaPostgress conexao) {
        this.conexao = conexao;
    }

    // CREATE
    public void inserir(String nome, String cpf) throws SQLException {
        String sql = "INSERT INTO cliente (nome, cpf) VALUES (?, ?)";
        PreparedStatement pst = conexao.getCon().prepareStatement(sql);
        pst.setString(1, nome);
        pst.setString(2, cpf);
        pst.executeUpdate();
    }

    // READ
    public void listarTodos() throws SQLException {
        String sql = "SELECT * FROM cliente";
        ResultSet rs = conexao.stmt.executeQuery(sql);
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " - " + rs.getString("nome"));
        }
    }

    // UPDATE
    public void atualizar(int id, String novoNome) throws SQLException {
        String sql = "UPDATE cliente SET nome = ? WHERE id = ?";
        PreparedStatement pst = conexao.getCon().prepareStatement(sql);
        pst.setString(1, novoNome);
        pst.setInt(2, id);
        pst.executeUpdate();
    }

    // DELETE
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM cliente WHERE id = ?";
        PreparedStatement pst = conexao.getCon().prepareStatement(sql);
        pst.setInt(1, id);
        pst.executeUpdate();
    }
}
