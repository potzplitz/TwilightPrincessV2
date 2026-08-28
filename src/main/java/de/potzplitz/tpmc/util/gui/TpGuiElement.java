package de.potzplitz.tpmc.util.gui;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class TpGuiElement {

    private final ItemStack itemStack;

    private TpGuiClickCallback clickCallback;

    public TpGuiElement(Material material) {
        this.itemStack = new ItemStack(material);
    }

    public TpGuiElement(ItemStack itemStack) {
        this.itemStack = itemStack;
    }

    public TpGuiElement setDisplayName(String name) {

        ItemMeta meta = itemStack.getItemMeta();

        meta.displayName(Component.text(name));

        itemStack.setItemMeta(meta);

        return this;
    }

    public TpGuiElement setLore(String... lore) {

        ItemMeta meta = itemStack.getItemMeta();

        meta.lore(
                java.util.Arrays.stream(lore)
                        .map(Component::text)
                        .toList()
        );

        itemStack.setItemMeta(meta);

        return this;
    }

    public TpGuiElement onClick(TpGuiClickCallback callback) {
        this.clickCallback = callback;
        return this;
    }

    public ItemStack getItemStack() {
        return itemStack;
    }

    public void handleClick(Player player, InventoryClickEvent event) {

        if (clickCallback == null) {
            return;
        }

        clickCallback.onClick(player, event);
    }
}