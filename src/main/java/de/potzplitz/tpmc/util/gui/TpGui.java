package de.potzplitz.tpmc.util.gui;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;

public class TpGui {

    private final TpGuiHolder holder;

    private Inventory inventory;

    private String title;
    private int size = 27;
    private Material material = Material.WHITE_STAINED_GLASS_PANE;

    private final Map<Integer, TpGuiElement> elements = new HashMap<>();

    public TpGui(String title) {
        this.title = title;
        this.holder = new TpGuiHolder(this);
    }

    public TpGui setGuiSize(int size) {
        this.size = size;
        return this;
    }

    public TpGui setFillMaterial(Material material) {
        this.material = material;
        return this;
    }

    public TpGui add(int slot, TpGuiElement element) {

        if (slot < 0 || slot >= size) {
            throw new IllegalArgumentException(
                    "Slot " + slot + " is outside GUI size " + size
            );
        }

        elements.put(slot, element);

        return this;
    }

    public void open(Player player) {

        this.inventory = Bukkit.createInventory(
                holder,
                size,
                Component.text(title)
        );

        // Hintergrund
        ItemStack fillItem = new ItemStack(material);

        for (int i = 0; i < size; i++) {
            inventory.setItem(i, fillItem);
        }

        // Elemente
        for (Map.Entry<Integer, TpGuiElement> entry : elements.entrySet()) {

            inventory.setItem(
                    entry.getKey(),
                    entry.getValue().getItemStack()
            );
        }

        player.openInventory(inventory);
    }

    public void handleClick(InventoryClickEvent event) {

        int slot = event.getRawSlot();

        if (slot < 0 || slot >= size) {
            return;
        }

        TpGuiElement element = elements.get(slot);

        if (element == null) {
            return;
        }

        element.handleClick(
                (Player) event.getWhoClicked(),
                event
        );
    }

    public void close(Player player) {
        player.closeInventory();
    }

    public Inventory getInventory() {
        return inventory;
    }
}