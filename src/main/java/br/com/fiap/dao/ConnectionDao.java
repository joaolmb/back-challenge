// src/main/java/br/com/fiap/dao/ConnectionDao.java
package br.com.fiap.dao;

import br.com.fiap.model.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ConnectionDao {

    private static List<Connection> connections = new ArrayList<>();
    private static long sequence = 0;

    public Connection save(Connection connection) {
        connection.setId(++sequence);
        connections.add(connection);
        return connection;
    }

    public List<Connection> findAll() {
        return new ArrayList<>(connections);
    }

    public Connection findById(Long id) {
        Optional<Connection> optional = connections.stream().filter(c -> c.getId().equals(id)).findFirst();
        return optional.orElse(null);
    }

    public boolean delete(Long id) {
        Connection connection = findById(id);
        if (connection != null) {
            connections.remove(connection);
            return true;
        }
        return false;
    }
}