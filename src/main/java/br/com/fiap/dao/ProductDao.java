package br.com.fiap.dao;

import br.com.fiap.factory.ConnectionFactory;
import br.com.fiap.exception.EntidadeNaoEncontradaException;
import br.com.fiap.model.Product;

import java.sql.*;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

public class ProductDao {
    private Connection conexao;
    public ProductDao() throws SQLException {
        conexao = ConnectionFactory.getConnection();
    }

    public void cadastrar(Product p) throws SQLException {
        PreparedStatement stm = conexao.prepareStatement(
                "INSERT INTO tb_product (id, name, category, suggested_price, initial_stock, current_stock, created_at) VALUES (seq_product.nextval, ?, ?, ?, ?, ?, SYSTIMESTAMP)",
                new String[] {"id"});
        stm.setString(1, p.getName());
        stm.setString(2, p.getCategory());
        stm.setDouble(3, p.getSuggestedPrice() == null ? 0.0 : p.getSuggestedPrice());
        stm.setInt(4, p.getInitialStock() == null ? 0 : p.getInitialStock());
        stm.setInt(5, p.getCurrentStock() == null ? 0 : p.getCurrentStock());
        stm.executeUpdate();
        ResultSet keys = stm.getGeneratedKeys();
        if (keys.next()) p.setId(keys.getLong(1));
    }

    public List<Product> listar() throws SQLException {
        PreparedStatement stm = conexao.prepareStatement("SELECT * FROM tb_product");
        ResultSet rs = stm.executeQuery();
        List<Product> lista = new ArrayList<>();
        while (rs.next()) {
            Long id = rs.getLong("id");
            String name = rs.getString("name");
            String category = rs.getString("category");
            Double suggestedPrice = rs.getDouble("suggested_price");
            Integer initialStock = rs.getInt("initial_stock");
            Integer currentStock = rs.getInt("current_stock");
            Timestamp createdAtTs = rs.getTimestamp("created_at");
            OffsetDateTime createdAt = createdAtTs != null ? createdAtTs.toInstant().atOffset(ZoneOffset.UTC) : null;
            lista.add(new Product(id, name, category, suggestedPrice, initialStock, currentStock, createdAt));
        }
        return lista;
    }

    public Product pesquisar(Long id) throws SQLException, EntidadeNaoEncontradaException {
        PreparedStatement stm = conexao.prepareStatement("SELECT * FROM tb_product WHERE id = ?");
        stm.setLong(1, id);
        ResultSet rs = stm.executeQuery();
        if (!rs.next()) throw new EntidadeNaoEncontradaException("Product not found");
        String name = rs.getString("name");
        String category = rs.getString("category");
        Double suggestedPrice = rs.getDouble("suggested_price");
        Integer initialStock = rs.getInt("initial_stock");
        Integer currentStock = rs.getInt("current_stock");
        Timestamp createdAtTs = rs.getTimestamp("created_at");
        OffsetDateTime createdAt = createdAtTs != null ? createdAtTs.toInstant().atOffset(ZoneOffset.UTC) : null;
        return new Product(id, name, category, suggestedPrice, initialStock, currentStock, createdAt);
    }

    public void atualizar(Product p) throws SQLException, EntidadeNaoEncontradaException {
        PreparedStatement stm = conexao.prepareStatement(
                "UPDATE tb_product SET name = ?, category = ?, suggested_price = ?, initial_stock = ?, current_stock = ? WHERE id = ?");
        stm.setString(1, p.getName());
        stm.setString(2, p.getCategory());
        stm.setDouble(3, p.getSuggestedPrice() == null ? 0.0 : p.getSuggestedPrice());
        stm.setInt(4, p.getInitialStock() == null ? 0 : p.getInitialStock());
        stm.setInt(5, p.getCurrentStock() == null ? 0 : p.getCurrentStock());
        stm.setLong(6, p.getId());
        int linhas = stm.executeUpdate();
        if (linhas == 0) throw new EntidadeNaoEncontradaException("Product not found to update");
    }

    public void remover(Long id) throws SQLException, EntidadeNaoEncontradaException {
        PreparedStatement stm = conexao.prepareStatement("DELETE FROM tb_product WHERE id = ?");
        stm.setLong(1, id);
        int linhas = stm.executeUpdate();
        if (linhas == 0) throw new EntidadeNaoEncontradaException("Product not found to remove");
    }

    public List<Product> pesquisarPorNome(String nome) throws SQLException {
        PreparedStatement stm = conexao.prepareStatement("SELECT * FROM tb_product WHERE LOWER(name) LIKE ?");
        stm.setString(1, "%" + nome.toLowerCase() + "%");
        ResultSet rs = stm.executeQuery();
        List<Product> lista = new ArrayList<>();
        while (rs.next()) {
            Long id = rs.getLong("id");
            String name = rs.getString("name");
            String category = rs.getString("category");
            Double suggestedPrice = rs.getDouble("suggested_price");
            Integer initialStock = rs.getInt("initial_stock");
            Integer currentStock = rs.getInt("current_stock");
            Timestamp createdAtTs = rs.getTimestamp("created_at");
            OffsetDateTime createdAt = createdAtTs != null ? createdAtTs.toInstant().atOffset(ZoneOffset.UTC) : null;
            lista.add(new Product(id, name, category, suggestedPrice, initialStock, currentStock, createdAt));
        }
        return lista;
    }

    public void fecharConexao() throws SQLException { conexao.close(); }
}
