package ro.example.lab7.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ro.example.lab7.model.Event;

import java.util.List;
import java.util.Optional;

@Repository
public class EventRepository {

    private final JdbcTemplate jdbcTemplate;

    public EventRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Event> findAll() {
        String sql = "SELECT id, name, category FROM events";

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Event(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("category")
                )
        );
    }


    public Optional<Event> findById(long id) {
        String sql = """
            SELECT id, name, category
            FROM events
            WHERE id = ?
            """;

        List<Event> events = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new Event(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("category")
                ),
                id
        );

        return events.stream().findFirst();
    }

    public Long save(String name, String category) {
        String sql = """
            INSERT INTO events (name, category)
            VALUES (?, ?)
            RETURNING id
            """;

        return jdbcTemplate.queryForObject(
                sql,
                Long.class,
                name,
                category
        );
    }

    public int deleteById(long id) {
        String sql = "DELETE FROM events WHERE id = ?";

        return jdbcTemplate.update(sql, id);
    }

    public int updateById(long id, String name, String category) {
        String sql = """
            UPDATE events
            SET name = ?, category = ?
            WHERE id = ?
            """;

        return jdbcTemplate.update(sql, name, category, id);
    }

}
