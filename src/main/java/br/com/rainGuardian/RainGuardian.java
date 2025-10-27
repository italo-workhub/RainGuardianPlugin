package br.com.rainGuardian;

import org.bukkit.plugin.java.JavaPlugin;

public final class RainGuardian extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new ListenerTempo(), this);
        getLogger().info("RainGuardian iniciado com sucesso!");

        getCommand("limpar").setExecutor(new ComandoLimpar());

    }

    @Override
    public void onDisable() {
        getLogger().info("RainGuardian desativado com sucesso!");
    }
}
