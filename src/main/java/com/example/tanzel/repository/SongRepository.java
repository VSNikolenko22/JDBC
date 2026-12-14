package com.example.tanzel.repository;

import com.example.tanzel.model.Song;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class SongRepository {
    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Song> rowMapper = (rs, rowNum) -> new Song(
            rs.getLong("id"), rs.getString("title"), rs.getString("performer"),
            rs.getString("genre"), rs.getInt("duration_seconds"));

    public SongRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Song> findAll() {
        return jdbcTemplate.query("SELECT id, title, performer, genre, duration_seconds FROM songs ORDER BY id", rowMapper);
    }

    public Optional<Song> findById(long id) {
        return jdbcTemplate.query("SELECT id, title, performer, genre, duration_seconds FROM songs WHERE id = ?", rowMapper, id)
                .stream().findFirst();
    }

    public List<Song> search(String query) {
        String pattern = "%" + query.trim().toLowerCase() + "%";
        return jdbcTemplate.query("SELECT id, title, performer, genre, duration_seconds FROM songs " +
                "WHERE LOWER(title) LIKE ? OR LOWER(performer) LIKE ? OR LOWER(genre) LIKE ? ORDER BY id",
                rowMapper, pattern, pattern, pattern);
    }

    public Song save(Song song) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            var statement = connection.prepareStatement(
                    "INSERT INTO songs (title, performer, genre, duration_seconds) VALUES (?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, song.getTitle());
            statement.setString(2, song.getPerformer());
            statement.setString(3, song.getGenre());
            statement.setInt(4, song.getDurationSeconds());
            return statement;
        }, keyHolder);
        song.setId(keyHolder.getKey().longValue());
        return song;
    }

    public boolean update(Song song) {
        return jdbcTemplate.update("UPDATE songs SET title = ?, performer = ?, genre = ?, duration_seconds = ? WHERE id = ?",
                song.getTitle(), song.getPerformer(), song.getGenre(), song.getDurationSeconds(), song.getId()) > 0;
    }

    public boolean deleteById(long id) {
        return jdbcTemplate.update("DELETE FROM songs WHERE id = ?", id) > 0;
    }
}
