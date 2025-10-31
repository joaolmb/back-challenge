// src/main/java/br/com/fiap/dao/SaleDao.java
package br.com.fiap.dao;

import br.com.fiap.model.Sale;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SaleDao {

    private static List<Sale> sales = new ArrayList<>();
    private static long sequence = 0;

    public Sale save(Sale sale) {
        sale.setId(++sequence);
        sales.add(sale);
        return sale;
    }

    public List<Sale> findAll() {
        return new ArrayList<>(sales);
    }

    public Sale findById(Long id) {
        Optional<Sale> optional = sales.stream().filter(s -> s.getId().equals(id)).findFirst();
        return optional.orElse(null);
    }
}