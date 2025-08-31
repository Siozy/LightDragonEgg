package siozy.start.lightdragonegg.menus;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.novasparkle.lunaspring.API.menus.AMenu;
import org.novasparkle.lunaspring.API.menus.items.Item;
import siozy.start.lightdragonegg.config.Config;
import siozy.start.lightdragonegg.menus.items.CancelButton;
import siozy.start.lightdragonegg.menus.items.ConfirmButton;

public class ConfirmMenu extends AMenu {
    private final ConfigurationSection confirmButtonSection;
    private final ConfigurationSection cancelButtonSection;

    public ConfirmMenu(Player player) {
        super(player);
        this.initialize(Config.self(), true);
        this.confirmButtonSection = Config.getSection("confirmButton");
        this.cancelButtonSection = Config.getSection("cancelButton");
    }

    @Override
    public void onOpen(InventoryOpenEvent inventoryOpenEvent) {
        int giveAmount = Config.getInt("settings.giveAmount");
        for (int slot : cancelButtonSection.getIntegerList("slots")) {
            CancelButton cancelButton = new CancelButton(cancelButtonSection, slot);
            this.addItems(cancelButton);
        }
        for (int slot : confirmButtonSection.getIntegerList("slots")) {
            ConfirmButton confirmButton = new ConfirmButton(confirmButtonSection, slot);
            confirmButton.replaceLore(l -> l.replace("[giveAmount]", String.valueOf(giveAmount)));
            this.addItems(confirmButton);
        }

        this.insertAllItems();
    }

    @Override
    public void onClick(InventoryClickEvent inventoryClickEvent) {
        inventoryClickEvent.setCancelled(true);

        Item confirmItem = this.findFirstItem(ConfirmButton.class);
        Item cancelItem = this.findFirstItem(CancelButton.class);

        if (confirmItem != null) {
            confirmItem.onClick(inventoryClickEvent);
            inventoryClickEvent.getWhoClicked().closeInventory();
        }
        if (cancelItem != null) {
            cancelItem.onClick(inventoryClickEvent);
        }
    }

    @Override
    public void onClose(InventoryCloseEvent inventoryCloseEvent) {

    }

    @Override
    public void onDrag(InventoryDragEvent inventoryDragEvent) {

    }
}
