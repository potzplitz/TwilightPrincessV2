package de.potzplitz.tpmc.commands;

import de.potzplitz.tpmc.gui.GameSelectGui;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.sql.SQLException;

public class GamesCommand implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {

        if(!(commandSender instanceof  Player player)) {
            commandSender.sendMessage("This command can only be executed by a player!");
            return true;
        }

        GameSelectGui gui = new GameSelectGui();
        try {
            gui.show(player);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return true;
    }
}