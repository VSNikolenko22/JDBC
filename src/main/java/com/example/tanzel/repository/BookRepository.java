package com.example.tanzel.repository;

import com.example.tanzel.model.Book;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class BookRepository {
    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Book> rowMapper = (rs, rowNum) -> new Book(
            rs.getLong("id"), rs.getString("title"), rs.getString("author"),
            rs.getInt("publication_year"), rs.getBigDecimal("price"));

    public BookRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Book> findAll() {
        return jdbcTemplate.query("SELECT id, title, author, publication_year, price FROM books ORDER BY id", rowMapper);
    }

    public Optional<Book> findById(long id) {
        return jdbcTemplate.query("SELECT id, title, author, publication_year, price FROM books WHERE id = ?", rowMapper, id)
                .stream().findFirst();
    }

    public List<Book> search(String query) {
        String pattern = "%" + query.trim().toLowerCase() + "%";
        return jdbcTemplate.query("SELECT id, title, author, publication_year, price FROM books " +
                "WHERE LOWER(title) LIKE ? OR LOWER(author) LIKE ? ORDER BY id", rowMapper, pattern, pattern);
    }

    public Book save(Book book) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            var statement = connection.prepareStatement(
                    "INSERT INTO books (title, author, publication_year, price) VALUES (?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, book.getTitle());
            statement.setString(2, book.getAuthor());
            statement.setInt(3, book.getPublicationYear());
            statement.setBigDecimal(4, book.getPrice());
            return statement;
        }, keyHolder);
        book.setId(keyHolder.getKey().longValue());
        return book;
    }

    public boolean update(Book book) {
        return jdbcTemplate.update("UPDATE books SET title = ?, author = ?, publication_year = ?, price = ? WHERE id = ?",
                book.getTitle(), book.getAuthor(), book.getPublicationYear(), book.getPrice(), book.getId()) > 0;
    }

    public boolean deleteById(long id) {
        return jdbcTemplate.update("DELETE FROM books WHERE id = ?", id) > 0;
    }
}
