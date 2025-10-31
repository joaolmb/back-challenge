package br.com.fiap.dao;

import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.exception.EntidadeNaoEncontradaException;
import br.com.fiap.model.User;

import java.sql.*;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

public class UserDao {
    private Connection conexao;

    public UserDao() throws SQLException {
        this.conexao = ConnectionFactory.getConnection();
    }

    public void cadastrar(User user) throws SQLException {
        PreparedStatement stm = conexao.prepareStatement(
                "INSERT INTO tb_user (id, name, email, password, user_type, city, created_at) VALUES (seq_user.nextval, ?, ?, ?, ?, ?, SYSTIMESTAMP)",
                new String[] {"id"});
        stm.setString(1, user.getName());
        stm.setString(2, user.getEmail());
        stm.setString(3, user.getPassword());
        stm.setString(4, user.getUserType());
        stm.setString(5, user.getCity());
        stm.executeUpdate();
        ResultSet generatedKeys = stm.getGeneratedKeys();
        if (generatedKeys.next()) {
            user.setId(generatedKeys.getLong(1));
        }
    }

    public List<User> listar() throws SQLException {
        PreparedStatement stm = conexao.prepareStatement("SELECT * FROM tb_user");
        ResultSet rs = stm.executeQuery();
        List<User> lista = new ArrayList<>();
        while (rs.next()) {
            Long id = rs.getLong("id");
            String name = rs.getString("name");
            String email = rs.getString("email");
            String password = rs.getString("password");
            String userType = rs.getString("user_type");
            String city = rs.getString("city");
            Timestamp createdAtTs = rs.getTimestamp("created_at");
            OffsetDateTime createdAt = createdAtTs != null ? createdAtTs.toInstant().atOffset(ZoneOffset.UTC) : null;
            lista.add(new User(id, name, email, password, userType, city, createdAt));
        }
        return lista;
    }

    public User pesquisar(Long id) throws SQLException, EntidadeNaoEncontradaException {
        PreparedStatement stm = conexao.prepareStatement("SELECT * FROM tb_user WHERE id = ?");
        stm.setLong(1, id);
        ResultSet rs = stm.executeQuery();
        if (!rs.next()) throw new EntidadeNaoEncontradaException("User not found");
        String name = rs.getString("name");
        String email = rs.getString("email");
        String password = rs.getString("password");
        String userType = rs.getString("user_type");
        String city = rs.getString("city");
        Timestamp createdAtTs = rs.getTimestamp("created_at");
        OffsetDateTime createdAt = createdAtTs != null ? createdAtTs.toInstant().atOffset(ZoneOffset.UTC) : null;
        return new User(id, name, email, password, userType, city, createdAt);
    }

    public void atualizar(User user) throws SQLException, EntidadeNaoEncontradaException {
        PreparedStatement stm = conexao.prepareStatement(
                "UPDATE tb_user SET name = ?, email = ?, password = ?, user_type = ?, city = ? WHERE id = ?");
        stm.setString(1, user.getName());
        stm.setString(2, user.getEmail());
        stm.setString(3, user.getPassword());
        stm.setString(4, user.getUserType());
        stm.setString(5, user.getCity());
        stm.setLong(6, user.getId());
        int linhas = stm.executeUpdate();
        if (linhas == 0) throw new EntidadeNaoEncontradaException("User not found to update");
    }

    public void remover(Long id) throws SQLException, EntidadeNaoEncontradaException {
        PreparedStatement stm = conexao.prepareStatement("DELETE FROM tb_user WHERE id = ?");
        stm.setLong(1, id);
        int linhas = stm.executeUpdate();
        if (linhas == 0) throw new EntidadeNaoEncontradaException("User not found to delete");
    }

    public User findByEmail(String email) throws SQLException {
        PreparedStatement stm = conexao.prepareStatement("SELECT * FROM tb_user WHERE email = ?");
        stm.setString(1, email);
        ResultSet rs = stm.executeQuery();
        if (!rs.next()) return null;
        Long id = rs.getLong("id");
        String name = rs.getString("name");
        String password = rs.getString("password");
        String userType = rs.getString("user_type");
        String city = rs.getString("city");
        Timestamp createdAtTs = rs.getTimestamp("created_at");
        OffsetDateTime createdAt = createdAtTs != null ? createdAtTs.toInstant().atOffset(ZoneOffset.UTC) : null;
        return new User(id, name, email, password, userType, city, createdAt);
    }

    public void fecharConexao() throws SQLException {
        conexao.close();
    }
}
