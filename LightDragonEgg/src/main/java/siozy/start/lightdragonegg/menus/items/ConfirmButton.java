package siozy.start.lightdragonegg.menus.items;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.jetbrains.annotations.Range;
import org.novasparkle.lunaspring.API.menus.items.Item;
import org.novasparkle.lunaspring.API.util.utilities.Utils;
import org.satellite.progiple.satejewels.SateJewels;
import siozy.start.lightdragonegg.config.Config;

public class ConfirmButton extends Item {

    public ConfirmButton(ConfigurationSection section, @Range(from = 0L, to = 53L) int slot) {
        super(section, slot);
    }

    @Override
    @SuppressWarnings("all")
    public Item onClick(InventoryClickEvent e) {
        ConfigurationSection settingsSection = Config.getSection("settings");

        Player player = e.getWhoClicked().getKiller();
        Utils.Items.remove(player.getInventory().getContents(), Material.DRAGON_EGG, 1);
        SateJewels.getINSTANCE().getSjapi().giveJewels(player, settingsSection.getInt("giveAmount"));
        Config.sendMessage(player, "onGetJewels", "amount-%-" + settingsSection.getInt("giveAmount"));
        Bukkit.getOnlinePlayers().forEach(p -> Config.sendMessage(p, "onPlayerGetJewels", "player-%-" + player.getName(), "amount-%-" + settingsSection.getInt("giveAmount")));

        return this;
    }
}
