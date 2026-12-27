package pl.aleksander.economy;

import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.Criteria;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

public class EconomyVaultPlugin extends JavaPlugin implements Listener {

    private Economy econ;

    @Override
    public void onEnable() {
        setupEconomy();
        getServer().getPluginManager().registerEvents(this, this);

        Bukkit.getScheduler().runTaskTimer(this, () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                updateScoreboard(player);
            }
        }, 20L, 20L);

        getLogger().info("EconomyVaultPlugin włączony ze scoreboardem.");
    }

    @Override
    public void onDisable() {
        getLogger().info("EconomyVaultPlugin wyłączony.");
    }

    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) {
            getLogger().warning("Nie znaleziono Vault! Scoreboard pokaże 0.00.");
            return false;
        }
        RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) {
            getLogger().warning("Brak pluginu ekonomii podpiętego pod Vault!");
            return false;
        }
        econ = rsp.getProvider();
        return econ != null;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        updateScoreboard(event.getPlayer());
    }

    private void updateScoreboard(Player player) {
        Scoreboard board = Bukkit.getScoreboardManager().getNewScoreboard();
        Objective obj = board.registerNewObjective(
                "economy",
                Criteria.DUMMY,
                ChatColor.GOLD + "" + ChatColor.BOLD + "EKONOMIA"
        );
        obj.setDisplaySlot(DisplaySlot.SIDEBAR);

        double balance = (econ != null) ? econ.getBalance(player) : 0.0;

        obj.getScore(ChatColor.GRAY + "----------------").setScore(5);
        obj.getScore(ChatColor.WHITE + "Gracz: " + ChatColor.YELLOW + player.getName()).setScore(4);
        obj.getScore(ChatColor.WHITE + "Saldo: " + ChatColor.GREEN + String.format("%.2f $", balance)).setScore(3);
        obj.getScore(ChatColor.WHITE + "Online: " + ChatColor.AQUA + Bukkit.getOnlinePlayers().size()).setScore(2);
        obj.getScore(ChatColor.DARK_GRAY + "----------------").setScore(1);

        player.setScoreboard(board);
    }
}
