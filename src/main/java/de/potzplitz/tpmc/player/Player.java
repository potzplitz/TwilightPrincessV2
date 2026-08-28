package de.potzplitz.tpmc.player;

import de.potzplitz.tpmc.Tpmc;
import de.potzplitz.tpmc.db.Database;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class Player {
    private final Database db;
    public Player() throws SQLException {
        this.db = new Database();
    }
    public void registerPlayer(String uuid, String username) {

        String query = "SELECT count(1) as cnt from player where uuid = :uuid";
        this.db.bindValue("uuid", uuid);
        try {
            this.db.query(query);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if(Integer.parseInt(this.db.result().getFirst().get("cnt").toString()) <= 0) {
            try {
                firstJoin(uuid, username);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
    protected void firstJoin(String uuid, String playername) throws SQLException {
        String query = "INSERT into player (uuid, first_joined, last_joined, playername) values (:uuid, current_date, current_date, :playername)";

        this.db.bindValue("uuid", uuid);
        this.db.bindValue("playername", playername);
        this.db.query(query);

    }
    private List<Map<String, Object>> getPlayer(String player_id) {
        String query = "SELECT * from player where uuid = :uuid";

        this.db.bindValue("uuid", player_id);
        try {
            this.db.query(query);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return this.db.result();
    }
}