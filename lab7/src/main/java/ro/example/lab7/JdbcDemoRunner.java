
package ro.example.lab7;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@Component
@Profile("jdbc-demo")
public class JdbcDemoRunner implements CommandLineRunner {

    private final DataSource dataSource;

    public JdbcDemoRunner(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) throws Exception {

        String sql = """
            SELECT id, name, category
            FROM events
            WHERE id = ?
            """;

        long eventId = 2L;

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, eventId);

            try (ResultSet rs = statement.executeQuery()) {

                if (rs.next()) {
                    long id = rs.getLong("id");
                    String name = rs.getString("name");
                    String category = rs.getString("category");

                    System.out.println(
                            id + " | " + name + " | " + category
                    );
                } else {
                    System.out.println("Event not found!");
                }
            }
        }
    }
}
