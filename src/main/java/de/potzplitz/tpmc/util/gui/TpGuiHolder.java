package de.potzplitz.tpmc.util.gui;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.jetbrains.annotations.NotNull;

public class TpGuiHolder implements InventoryHolder {

    private final TpGui gui;

    public TpGuiHolder(TpGui gui) {
        this.gui = gui;
    }

    public TpGui getGui() {
        return gui;
    }

    @Override
    public @NotNull Inventory getInventory() {
        return gui.getInventory();
    }
}