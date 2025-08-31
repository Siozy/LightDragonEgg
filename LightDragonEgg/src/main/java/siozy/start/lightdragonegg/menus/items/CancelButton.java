package siozy.start.lightdragonegg.menus.items;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.jetbrains.annotations.Range;
import org.novasparkle.lunaspring.API.menus.MenuManager;
import org.novasparkle.lunaspring.API.menus.items.Item;
import siozy.start.lightdragonegg.config.Config;
import siozy.start.lightdragonegg.menus.ConfirmMenu;

public class CancelButton extends Item {

    public CancelButton(ConfigurationSection section, @Range(from = 0L, to = 53L) int slot) {
        super(section, slot);
    }

    @Override
    public Item onClick(InventoryClickEvent e) {
        Config.sendMessage(e.getWhoClicked().getKiller(), "canceled");
        MenuManager.openInventory(new ConfirmMenu(e.getWhoClicked().getKiller()));
        return this;
    }
}
