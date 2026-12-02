package hu.nye.progtech.repository;

import hu.nye.progtech.config.DatabaseConfig;
import hu.nye.progtech.model.GameState;
import hu.nye.progtech.model.Player;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GameStateRepository extends BaseRepository {

    public GameStateRepository(Connection connection)
    {
        super(connection);
    }

    public String getTable()
    {
        return "game_states";
    }

    // INSERT
    public GameState save(GameState gameState) throws SQLException {

        String sql = """
            INSERT INTO %s (number_of_rows, number_of_columns, map)
            VALUES (?, ?, ?)
            """.formatted(getTable());

             PreparedStatement ps = this.connection.prepareStatement(
                 sql,
                 Statement.RETURN_GENERATED_KEYS
             );

            ps.setInt(2, gameState.getNumberOfColumns());
            ps.setInt(1, gameState.getNumberOfRows());
            ps.setString(3, gameState.getMap());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

        if (rs.next()) {
            gameState.setId(rs.getLong(1));
        }

        return gameState;
    }

    // SELECT ALL
    public List<GameState> findAll() throws SQLException {

        List<GameState> gameStates = new ArrayList<>();

        String sql = """
            SELECT * FROM %s
            """.formatted(getTable());

        Connection conn = DatabaseConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            gameStates.add(
                new GameState(
                        rs.getLong("id"),
                        rs.getInt("number_of_rows"),
                        rs.getInt("number_of_columns"),
                        rs.getString("map")
                )
            );
        }

        return gameStates;
    }

    // SELECT BY ID
    public GameState findById(Long id) throws SQLException {

        String sql = """
            SELECT * FROM %s WHERE id = ?
            """.formatted(getTable());

        try (Connection conn = DatabaseConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new GameState(
                        rs.getLong("id"),
                        rs.getInt("number_of_rows"),
                        rs.getInt("number_of_columns"),
                        rs.getString("map")
                );
            }
        }

        return null;
    }

    // UPDATE
    public void update(GameState gameState) throws SQLException {

        String sql = """
            UPDATE %s
            SET number_of_rows = ?, 
                number_of_columns = ?, 
                map = ?
            WHERE id = ?
            """.formatted(getTable());

        Connection conn = DatabaseConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, gameState.getNumberOfColumns());
        ps.setInt(2, gameState.getNumberOfRows());
        ps.setString(3, gameState.getMap());
        ps.setLong(4, gameState.getId());

        ps.executeUpdate();
    }

    public List<GameState> findAllByPlayer(Player player) throws SQLException {

        List<GameState> gameStates = new ArrayList<>();

        String sql = """
            SELECT * FROM %s WHERE player_id = ? ORDER BY step ASC
            """.formatted(getTable());

        Connection conn = DatabaseConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            gameStates.add(
                    new GameState(
                            rs.getLong("id"),
                            rs.getInt("number_of_rows"),
                            rs.getInt("number_of_columns"),
                            rs.getString("map")
                    )
            );
        }

        return gameStates;
    }
}