package com.evait.library.dao.impl;

import com.evait.library.config.DBUtil;
import com.evait.library.dao.AuthorDAO;
import com.evait.library.exception.DataAccessException;
import com.evait.library.model.Author;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AuthorDAOImpl implements AuthorDAO {

    @Override
    public void save(Author author) {
        String sql = "INSERT INTO authors (name, nationality) VALUES (?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, author.getName());
            ps.setString(2, author.getNationality());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) author.setId(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new DataAccessException("Failed to save author", e);
        }
    }

    @Override
    public Optional<Author> findById(int id) {
        String sql = "SELECT * FROM authors WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAccessException("Failed to find author id=" + id, e);
        }
    }

    @Override
    public List<Author> findAll() {
        List<Author> results = new ArrayList<>();
        String sql = "SELECT * FROM authors ORDER BY name";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) results.add(mapRow(rs));
        } catch (SQLException e) {
            throw new DataAccessException("Failed to list authors", e);
        }
        return results;
    }

    @Override
    public List<Author> search(String nameFragment) {
        List<Author> results = new ArrayList<>();
        String sql = "SELECT * FROM authors WHERE name LIKE ? ORDER BY name";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + nameFragment + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) results.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new DataAccessException("Failed to search authors", e);
        }
        return results;
    }

    @Override
    public void update(Author author) {
        String sql = "UPDATE authors SET name = ?, nationality = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, author.getName());
            ps.setString(2, author.getNationality());
            ps.setInt(3, author.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Failed to update author id=" + author.getId(), e);
        }
    }

    @Override
    public void deleteById(int id) {
        String sql = "DELETE FROM authors WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Failed to delete author id=" + id, e);
        }
    }

    private Author mapRow(ResultSet rs) throws SQLException {
        Author a = new Author();
        a.setId(rs.getInt("id"));
        a.setName(rs.getString("name"));
        a.setNationality(rs.getString("nationality"));
        return a;
    }
}
