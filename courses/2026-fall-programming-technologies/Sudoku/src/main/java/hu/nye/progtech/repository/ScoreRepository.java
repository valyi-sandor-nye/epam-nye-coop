package hu.nye.progtech.repository;

import hu.nye.progtech.config.DatabaseConfig;
import hu.nye.progtech.model.Score;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ScoreRepository extends BaseRepository {

    public ScoreRepository(Connection connection)
    {
        super(connection);
    }

    @Override
    public String getTable() {
        return "scoreboard";
    }

    // INSERT
    public Score save(Score gameState) throws SQLException {
        String sql = """
            INSERT INTO %s (number_of_rows, number_of_columns, map)
            VALUES (?, ?, ?)
            """.formatted(getTable());

             PreparedStatement ps = this.connection.prepareStatement(
                 sql,
                 Statement.RETURN_GENERATED_KEYS
             );

            ps.setLong(2, gameState.getPlayerId());
            ps.setInt(1, gameState.getScore());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

        if (rs.next()) {
            gameState.setId(rs.getLong(1));
        }

        return gameState;
    }

    // SELECT ALL
    public List<Score> findAll() throws SQLException {

        List<Score> scores = new ArrayList<>();

        String sql = """
            SELECT * FROM %s
            """.formatted(getTable());

        Connection conn = DatabaseConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            scores.add(
                new Score(
                        rs.getLong("id"),
                        rs.getLong("player_id"),
                        rs.getInt("score")
                )
            );
        }

        return scores;
    }

    // SELECT BY ID
    public Score findById(Long id) throws SQLException {

        String sql = """
            SELECT * FROM %s WHERE id = ?
        """.formatted(getTable());

        try (Connection conn = DatabaseConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Score(
                    rs.getLong("id"),
                    rs.getLong("player_id"),
                    rs.getInt("score")
                );
            }
        }

        return null;
    }

    // UPDATE
    public void update(Score score) throws SQLException {

        String sql = """
            UPDATE %s
            SET 
                score = ?
            WHERE id = ?
            """.formatted(getTable());

        Connection conn = DatabaseConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, score.getScore());
        ps.setLong(4, score.getId());

        ps.executeUpdate();
    }
}