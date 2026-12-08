package org.cuatrovientos.persistence;

import org.cuatrovientos.model.Book;
import org.cuatrovientos.persistence.ConnectionFactory;
import org.cuatrovientos.persistence.DatabaseInitializer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {

    private ConnectionFactory connectionFactory;
    public BookRepository() {
        this.connectionFactory = new ConnectionFactory();
        new DatabaseInitializer(this.connectionFactory).initialize();
    }

    /**
     * Mapea una fila del ResultSet a un objeto Book usando únicamente Strings para las fechas.
     */
    private Book map(ResultSet rs) throws SQLException {
        Book book = new Book();
        book.setId(rs.getInt("id"));
        book.setTitle(rs.getString("title"));
        book.setAuthor(rs.getString("author"));
        book.setStartDate(rs.getString("start_date"));
        book.setEndDate(rs.getString("end_date"));
        book.setRating(rs.getString("rating"));
        return book;
    }

    /**
     * READ (Lista de libros reservados)
     */
    public List<Book> findAll() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT id, title, author, start_date, end_date, rating FROM books";

        try (Connection connection = connectionFactory.open();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                books.add(map(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }

    /**
     * READ (Buscar por ID)
     */
    public Book findById(int id) {
        String sql = "SELECT id, title, author, start_date, end_date, rating FROM books WHERE id = ?";

        try (Connection connection = connectionFactory.open();
            PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return map(resultSet);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * CREATE (Reservar libro)
     */
    public boolean reservar(Book book) {
        String sql = """
                INSERT INTO books (title, author, start_date, end_date, rating)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = connectionFactory.open();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, book.getTitle());
            statement.setString(2, book.getAuthor());
            statement.setString(3, book.getStartDate());
            statement.setString(4, book.getEndDate());
            statement.setString(5, book.getRating());

            int affectedRows = statement.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * UPDATE (Valorar libro)
     */
    public boolean valorar(int id, String rating) {
        String sql = """
                UPDATE books
                SET rating = ?
                WHERE id = ?
                """;

        try (Connection connection = connectionFactory.open();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, rating);
            statement.setInt(2, id);

            int affectedRows = statement.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * DELETE (Devolver libro)
     */
    public boolean devolver(int id) {
        String sql = "DELETE FROM books WHERE id = ?";

        try (Connection connection = connectionFactory.open();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            int affectedRows = statement.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}