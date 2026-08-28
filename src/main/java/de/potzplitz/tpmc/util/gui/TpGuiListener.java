package de.potzplitz.tpmc.util.gui;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class TpGuiListener implements Listener {

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {

        if (!(event.getInventory().getHolder() instanceof TpGuiHolder holder)) {
            return;
        }

        event.setCancelled(true);

        holder.getGui().handleClick(event);
    }
}