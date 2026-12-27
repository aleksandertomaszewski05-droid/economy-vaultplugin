package pl.aleksander.economy;

import org.bukkit.plugin.java.JavaPlugin;

public class EconomyVaultPlugin extends JavaPlugin {
    @Override
    public void onEnable() {
        getLogger().info("EconomyVaultPlugin włączony.");
    }

    @Override
    public void onDisable() {
        getLogger().info("EconomyVaultPlugin wyłączony.");
    }
}
