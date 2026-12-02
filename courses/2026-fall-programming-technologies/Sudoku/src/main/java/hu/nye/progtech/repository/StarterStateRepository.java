package hu.nye.progtech.repository;

import hu.nye.progtech.config.DatabaseConfig;
import hu.nye.progtech.model.GameState;
import hu.nye.progtech.model.Player;
import hu.nye.progtech.model.StarterState;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StarterStateRepository extends BaseRepository {

    public StarterStateRepository(Connection connection)
    {
        super(connection);
    }

    public String getTable()
    {
        return "starter_states";
    }

    // SELECT ALL
    public List<StarterState> findAll() throws SQLException {

        List<StarterState> starterStates = new ArrayList<>();

        String sql = """
            SELECT * FROM %s
            """.formatted(getTable());

        Connection conn = DatabaseConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            starterStates.add(
                new StarterState(
                        rs.getLong("id"),
                        rs.getInt("number_of_rows"),
                        rs.getInt("number_of_columns"),
                        rs.getString("map")
                )
            );
        }

        return starterStates;
    }

    // SELECT BY ID
    public StarterState findById(Long id) throws SQLException {

        String sql = """
            SELECT * FROM %s WHERE id = ?
            """.formatted(getTable());

        try (Connection conn = DatabaseConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new StarterState(
                        rs.getLong("id"),
                        rs.getInt("number_of_rows"),
                        rs.getInt("number_of_columns"),
                        rs.getString("map")
                );
            }
        }

        return null;
    }
}