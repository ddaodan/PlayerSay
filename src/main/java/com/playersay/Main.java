package com.playersay;

import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        this.getCommand("playersay").setExecutor(new PlayerSayCommand(this));
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}