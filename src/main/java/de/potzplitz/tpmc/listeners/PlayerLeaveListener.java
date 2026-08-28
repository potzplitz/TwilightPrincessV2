package de.potzplitz.tpmc.listeners;

import de.potzplitz.tpmc.db.Database;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import de.potzplitz.tpmc.player.Player;
import org.bukkit.event.player.PlayerQuitEvent;

import java.sql.SQLException;

public class PlayerLeaveListener implements Listener {

    @EventHandler
    public void onJoin(PlayerQuitEvent event) throws SQLException {

        Database db = new Database();

        String query = "INSERT into playerlog (uuid, event, logtime) values (:uuid, :event, current_date)";

        db.bindValue("uuid", event.getPlayer().getUniqueId());
        db.bindValue("event", "LEAVE_SERVER");

        db.query(query);

    }
}