package de.potzplitz.tpmc.listeners;

import de.potzplitz.tpmc.db.Database;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import de.potzplitz.tpmc.player.Player;

import java.sql.SQLException;

public class PlayerJoinListener implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent event) throws SQLException {
        //event.getPlayer().sendMessage("§aWillkommen auf dem Server!");

        Player player = null;
        try {
            player = new Player();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        player.registerPlayer(String.valueOf(event.getPlayer().getUniqueId()), event.getPlayer().getName());

        Database db = new Database();

        String query = "INSERT into playerlog (uuid, event, logtime) values (:uuid, :event, current_date)";

        db.bindValue("uuid", event.getPlayer().getUniqueId());
        db.bindValue("event", "JOIN_SERVER");

        db.query(query);

        World world = Bukkit.getWorld("world");

        if(world == null) {
            event.getPlayer().sendMessage("bug");
            return;
        }

        Location location = new Location(world, 0.5, -51, 0.5);
        event.getPlayer().teleport(location);
    }
}