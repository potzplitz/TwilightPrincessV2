package de.potzplitz.tpmc.util.gui;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;

@FunctionalInterface
public interface TpGuiClickCallback {

    void onClick(Player player, InventoryClickEvent event);
}