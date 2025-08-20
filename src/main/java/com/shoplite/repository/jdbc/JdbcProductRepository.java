
package com.shoplite.repository.jdbc;

import com.shoplite.repository.ProductRepository;
import com.shoplite.model.Product;

import java.sql.*;
import java.util.*;
import java.math.BigDecimal;

public class JdbcProductRepository implements ProductRepository {

    @Override
    public long count() {
        String sql = "SELECT COUNT(*) FROM products";
        try (Connection con = DbConnection.getInstance().getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getLong(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    @Override
    public List<Product> findAll(int page, int size) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT id, name, description, price FROM products ORDER BY id LIMIT ? OFFSET ?";
        try (Connection con = DbConnection.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, size);
            ps.setInt(2, page * size);
            try(ResultSet rs = ps.executeQuery()){
                while (rs.next()) {
                    list.add(new Product(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getBigDecimal("price")
                    ));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public Optional<Product> findById(Long id) {
        String sql = "SELECT id, name, description, price FROM products WHERE id=?";
        try (Connection con = DbConnection.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, id);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    return Optional.of(new Product(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getBigDecimal("price")
                    ));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return Optional.empty();
    }

    @Override
    public void create(Product p) {
        String sql="INSERT INTO products(name, description, price) VALUES(?,?,?)";
        try (Connection con = DbConnection.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getDescription());
            ps.setBigDecimal(3, p.getPrice());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void update(Product p) {
        String sql="UPDATE products SET name=?, description=?, price=? WHERE id=?";
        try (Connection con = DbConnection.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getDescription());
            ps.setBigDecimal(3, p.getPrice());
            ps.setLong(4, p.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(Long id) {
        String sql="DELETE FROM products WHERE id=?";
        try (Connection con = DbConnection.getInstance().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
