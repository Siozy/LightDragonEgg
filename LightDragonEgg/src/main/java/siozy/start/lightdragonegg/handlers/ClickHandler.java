package siozy.start.lightdragonegg.handlers;

import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.novasparkle.lunaspring.API.menus.MenuManager;
import siozy.start.lightdragonegg.config.Config;
import siozy.start.lightdragonegg.menus.ConfirmMenu;

public class ClickHandler implements Listener {

    @EventHandler
    public void onClick(PlayerInteractEvent e) {
        if (!e.getAction().name().contains("RIGHT")) return;

        assert e.getItem() != null;
        if (e.getItem().getType() != Material.DRAGON_EGG) return;

        MenuManager.openInventory(new ConfirmMenu(e.getPlayer()));
        Config.sendMessage(e.getPlayer(), "onOpenMenu");
    }
}
