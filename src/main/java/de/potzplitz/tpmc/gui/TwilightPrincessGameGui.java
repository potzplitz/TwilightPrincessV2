package de.potzplitz.tpmc.gui;

import de.potzplitz.tpmc.db.Database;
import de.potzplitz.tpmc.game.CreateNewSafeFile;
import de.potzplitz.tpmc.game.SafeFileComponent;
import de.potzplitz.tpmc.util.gui.TpGui;
import de.potzplitz.tpmc.util.gui.TpGuiElement;
import io.papermc.paper.dialog.Dialog;
import io.papermc.paper.registry.data.dialog.ActionButton;
import io.papermc.paper.registry.data.dialog.DialogBase;
import io.papermc.paper.registry.data.dialog.action.DialogAction;
import io.papermc.paper.registry.data.dialog.input.DialogInput;
import io.papermc.paper.registry.data.dialog.type.DialogType;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickCallback;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class TwilightPrincessGameGui {
    private final CreateNewSafeFile sf = new CreateNewSafeFile();
    public void showTwilightPrincessUi(Player player) {

        TpGui gui = new TpGui("Create new game");
        gui.setGuiSize(27);
        gui.setFillMaterial(Material.WHITE_STAINED_GLASS_PANE);

        gui.add(11, new TpGuiElement(Material.BOOK).setDisplayName("Create a new Game").onClick((p, event) -> {
            this.showNewGameUi(p);
        }));

        gui.add(15, new TpGuiElement(Material.WRITTEN_BOOK).setDisplayName("Load Game").onClick((p, event) -> {
            this.showLoadGameUi(p);
        }));

        gui.open(player);
    }

    public void showNewGameUi(Player player) {

        TpGui gui = new TpGui("Create new game");
        gui.setGuiSize(27);
        gui.setFillMaterial(Material.WHITE_STAINED_GLASS_PANE);

        Database db = null;

        try {
            db = new Database();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String query = "SELECT * FROM save_slots WHERE uuid = :uuid";

        db.bindValue("uuid", player.getUniqueId().toString());

        try {
            db.query(query);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String[] slotNames = {
                "-- Empty Slot --",
                "-- Empty Slot --",
                "-- Empty Slot --"
        };

        String[] playerNames = new String[3];
        String[] horseNames = new String[3];

        // Datenbankdaten den jeweiligen Slots zuordnen
        for (Map<String, Object> result : db.result()) {

            int slotNumber = Integer.parseInt(result.get("slot_number").toString());

            if (slotNumber < 1 || slotNumber > 3) {
                continue;
            }

            int index = slotNumber - 1;

            if (result.get("slot_name") != null) {
                slotNames[index] = result.get("slot_name").toString();
            }

            if (result.get("player_name") != null) {
                playerNames[index] = result.get("player_name").toString();
            }

            if (result.get("horse_name") != null) {
                horseNames[index] = result.get("horse_name").toString();
            }
        }

        int[] guiSlots = {11, 13, 15};
        int[] deleteSlots = {20, 22, 24};

        for (int i = 0; i < 3; i++) {

            int slotNumber = i + 1;

            List<String> lore = new ArrayList<>();

            if (playerNames[i] != null && !playerNames[i].isEmpty()) {
                lore.add("Player: " + playerNames[i]);
            }

            if (horseNames[i] != null && !horseNames[i].isEmpty()) {
                lore.add("Horse: " + horseNames[i]);
            }

            gui.add(guiSlots[i], new TpGuiElement(Material.WRITABLE_BOOK)
                    .setDisplayName(slotNames[i])
                    .setLore(lore.toArray(new String[0]))
                    .onClick((p, event) -> {
                        this.showCreateFileUi(p, slotNumber);
                    }));

            if (!Objects.isNull(playerNames[i]) && !playerNames[i].isEmpty()) {
                gui.add(deleteSlots[i], new TpGuiElement(Material.RED_DYE)
                .setDisplayName("Delete Game")
                .onClick((p, event) -> {
                    // TODO: Savegame löschen
                    // this.deleteGame(p, slotNumber);
                }));
            }
        }

        gui.open(player);
    }

    public void showCreateFileUi(Player player, int slotId) {

        TpGui gui = new TpGui("Set up game (Slot " + slotId + ")");
        gui.setGuiSize(27);
        gui.setFillMaterial(Material.WHITE_STAINED_GLASS_PANE);

        gui.add(11, new TpGuiElement(Material.PAPER).setDisplayName("Set Save File Name").onClick((p, event) -> {
            this.showEditFileComponents((Player) event.getWhoClicked(), SafeFileComponent.SAVE_NAME, slotId);
        }));

        gui.add(13, new TpGuiElement(Material.PLAYER_HEAD).setDisplayName("Set Player Name").onClick((p, event) -> {
            this.showEditFileComponents((Player) event.getWhoClicked(), SafeFileComponent.PLAYER_NAME, slotId);
        }));

        gui.add(15, new TpGuiElement(Material.IRON_HORSE_ARMOR).setDisplayName("Set Horse Name").onClick((p, event) -> {
            this.showEditFileComponents((Player) event.getWhoClicked(), SafeFileComponent.HORSE_NAME, slotId);
        }));

        gui.add(26, new TpGuiElement(Material.ARROW).setDisplayName("Continue").onClick((p, event) -> {
            try {
                this.submitSaveFileData(p);
                gui.close(p);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }));

        gui.open(player);
    }

    public void showEditFileComponents(Player player, SafeFileComponent clickedComp, int slotId) {

        String playername = player.getName();
        String horseName = "Epona";

        String compText;

        if(clickedComp == SafeFileComponent.SAVE_NAME) {
            compText = "Please choose a Save File Name for slot " + slotId;
        } else if(clickedComp == SafeFileComponent.PLAYER_NAME) {
            compText = "Please Choose your Player Name. If you want to play with your Minecraft name, you can just leave it empty.";
        } else if(clickedComp == SafeFileComponent.HORSE_NAME) {
            compText = "Please choose a Name for your horse. If you leave it empty, it will be set to \"Epona\".";
        } else {
            compText = "";
        }

        player.showDialog(Dialog.create(builder -> builder
                .empty()
                .base(DialogBase.builder(Component.text(compText))
                        .inputs(List.of(
                                DialogInput.text("name", Component.text("Name"))
                                        .maxLength(32)
                                        .build()
                        ))
                        .build()
                )
                .type(DialogType.confirmation(
                        ActionButton.create(
                                Component.text("Confirm"),
                                null,
                                100,
                                DialogAction.customClick((view, audience) -> {
                                    String name = view.getText("name");
                                    try {
                                        sf.setSaveFileDetails(name, clickedComp, slotId);
                                    } catch (Exception e) {
                                        throw new RuntimeException(e);
                                    }
                                }, ClickCallback.Options.builder().uses(1).build())
                        ),
                        ActionButton.create(
                                Component.text("Cancel"),
                                null,
                                100,
                                null
                        )
                ))
        ));
    }

    public void submitSaveFileData(Player player) throws SQLException {
        sf.createSaveFile(player);
    }

    public void showLoadGameUi(Player player) {
        System.out.println("test");
    }
}