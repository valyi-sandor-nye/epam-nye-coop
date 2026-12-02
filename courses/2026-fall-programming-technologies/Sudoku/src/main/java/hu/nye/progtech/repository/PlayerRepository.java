package hu.nye.progtech.repository;

import hu.nye.progtech.config.DatabaseConfig;
import hu.nye.progtech.model.Player;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlayerRepository extends BaseRepository {

    public PlayerRepository(Connection connection)
    {
        super(connection);
    }

    public String getTable()
    {
        return "players";
    }

    // INSERT
    public Player save(Player player) throws SQLException {

        String sql = """
            INSERT INTO %s (name)
            VALUES (?)
            """.formatted(getTable());

             PreparedStatement ps = this.connection.prepareStatement(
                 sql,
                 Statement.RETURN_GENERATED_KEYS
             );

            ps.setString(1, player.getNickname());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

        if (rs.next()) {
            player.setId(rs.getLong(1));
        }

        return player;
    }

    // SELECT ALL
    public List<Player> findAll() throws SQLException {

        List<Player> gameStates = new ArrayList<>();

        String sql = """
            SELECT * 
            FROM %s
            """.formatted(getTable());

        Connection conn = DatabaseConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            gameStates.add(
                new Player(
                    rs.getLong("id"),
                    rs.getString("name")
                )
            );
        }

        return gameStates;
    }

    // SELECT BY ID
    public Player findById(Long id) throws SQLException {

        String sql = """
            SELECT * FROM %s WHERE id = ?
            """.formatted(getTable());

        try (Connection conn = DatabaseConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Player(
                    rs.getLong("id"),
                    rs.getString("nickname")
                );
            }
        }

        return null;
    }

    // SELECT BY NICKNAME
    public Player findByNickname(String nickname) throws SQLException {

        String sql = """
            SELECT * FROM %s WHERE nickname = ?
            """.formatted(getTable());

        try (Connection conn = DatabaseConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nickname);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Player(
                    rs.getLong("id"),
                    rs.getString("nickname")
                );
            }
        }

        return null;
    }

    // UPDATE
    public void update(Player player) throws SQLException {

        String sql = """
            UPDATE %s
            SET nickname = ?
            WHERE id = ?
            """.formatted(getTable());

        Connection conn = DatabaseConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, player.getNickname());
        ps.setLong(2, player.getId());

        ps.executeUpdate();
    }
}