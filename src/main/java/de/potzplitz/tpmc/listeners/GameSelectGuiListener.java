package de.potzplitz.tpmc.listeners;

import de.potzplitz.tpmc.gui.TwilightPrincessGameGui;
import de.potzplitz.tpmc.holders.GameSelectHolder;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class GameSelectGuiListener implements Listener {

    private TwilightPrincessGameGui tpui = new TwilightPrincessGameGui();

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if(!(event.getView().getTopInventory().getHolder() instanceof GameSelectHolder)) {
            return;
        }

        event.setCancelled(true);

        if (event.getRawSlot() == 13) {
            this.tpui.showTwilightPrincessUi((Player) event.getWhoClicked());
        }
    }
}