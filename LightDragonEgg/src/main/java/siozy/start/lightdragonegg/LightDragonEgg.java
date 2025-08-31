package siozy.start.lightdragonegg;

import org.bukkit.plugin.java.JavaPlugin;
import org.novasparkle.lunaspring.API.commands.LunaExecutor;
import org.novasparkle.lunaspring.LunaPlugin;
import siozy.start.lightdragonegg.config.Config;
import siozy.start.lightdragonegg.handlers.ClickHandler;

public final class LightDragonEgg extends LunaPlugin {
    private static LightDragonEgg instance;

    @Override
    public void onEnable() {
        instance = this;

        super.onEnable();

        Config.init();
        registerListeners(new ClickHandler());
        LunaExecutor.initialize(this, "#.commands");


    }

    @Override
    public void onDisable() {
        super.onDisable();
        // Plugin shutdown logic
    }

    public static LightDragonEgg getInstance() {
        return instance;
    }
}
