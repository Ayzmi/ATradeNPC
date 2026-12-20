package io.github.Ayzmi.aTradeNpc.economy;

import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.RegisteredServiceProvider;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Vault economy. The service is looked up lazily, because the economy plugin
 * (EssentialsX, CMI, ...) may register itself after ATradeNPC has enabled.
 */
public class VaultHook {

    private static final Logger LOGGER = Logger.getLogger("ATradeNPC");
    private static final DecimalFormat FORMAT = new DecimalFormat("#,##0.##", DecimalFormatSymbols.getInstance(Locale.US));

    private Economy economy;
    private String currencyFormat = "$%amount%";

    public void setCurrencyFormat(String currencyFormat) {
        this.currencyFormat = currencyFormat;
    }

    /** Forgets the cached provider, e.g. on reload when the economy plugin was replaced/reloaded. */
    public void reset() {
        economy = null;
    }

    private Economy economy() {
        if (economy == null && Bukkit.getPluginManager().getPlugin("Vault") != null) {
            RegisteredServiceProvider<Economy> rsp = Bukkit.getServicesManager().getRegistration(Economy.class);
            if (rsp != null) {
                economy = rsp.getProvider();
            }
        }
        return economy;
    }

    public boolean isAvailable() {
        return economy() != null;
    }

    public boolean has(OfflinePlayer player, double amount) {
        Economy eco = economy();
        if (eco == null || !Double.isFinite(amount)) {
            return false;
        }
        if (amount <= 0) {
            return true;
        }
        try {
            return eco.has(player, amount);
        } catch (RuntimeException e) {
            logError("has", player, amount, e);
            return false;
        }
    }

    public boolean withdraw(OfflinePlayer player, double amount) {
        Economy eco = economy();
        if (eco == null || !Double.isFinite(amount)) {
            return false;
        }
        if (amount <= 0) {
            return true;
        }
        try {
            return eco.withdrawPlayer(player, amount).transactionSuccess();
        } catch (RuntimeException e) {
            logError("withdraw", player, amount, e);
            return false;
        }
    }

    public boolean deposit(OfflinePlayer player, double amount) {
        Economy eco = economy();
        if (eco == null || !Double.isFinite(amount)) {
            return false;
        }
        if (amount <= 0) {
            return true;
        }
        try {
            return eco.depositPlayer(player, amount).transactionSuccess();
        } catch (RuntimeException e) {
            logError("deposit", player, amount, e);
            return false;
        }
    }

    private static void logError(String action, OfflinePlayer player, double amount, RuntimeException e) {
        LOGGER.log(Level.WARNING, "Vault " + action + " failed for " + player.getUniqueId() + " (" + amount + ")", e);
    }

    public String format(double amount) {
        synchronized (FORMAT) {
            return currencyFormat.replace("%amount%", FORMAT.format(amount));
        }
    }
}
