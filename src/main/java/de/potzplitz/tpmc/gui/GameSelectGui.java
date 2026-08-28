package de.potzplitz.tpmc.gui;

import de.potzplitz.tpmc.db.Database;
import de.potzplitz.tpmc.holders.GameSelectHolder;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.sql.SQLException;
import java.util.List;

public class GameSelectGui {
    public void show(Player player) throws SQLException {
        Inventory inventory = Bukkit.createInventory(new GameSelectHolder(), 27, Component.text("Game Selection"));

        ItemStack glass_pane = new ItemStack(Material.LIGHT_BLUE_STAINED_GLASS_PANE);
        ItemStack iron_sword = new ItemStack(Material.OMINOUS_TRIAL_KEY);

        //Database db = new Database();

        ItemMeta meta = iron_sword.getItemMeta();
        meta.displayName(Component.text("The Legend of Zelda: Twilight Princess"));
        meta.lore(List.of(
            Component.text("Play Twilight Princess in Minecraft!"),
            Component.text("3 playing")
        ));

        iron_sword.setItemMeta(meta);

        for(int i = 0; i < 27; i++) {
            if(i == 13) {
                inventory.setItem(i, iron_sword);
            } else {
                inventory.setItem(i, glass_pane);
            }
        }

        player.openInventory(inventory);
    }
}