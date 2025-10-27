package br.com.rainGuardian;

import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ComandoLimpar implements CommandExecutor {

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)){
            sender.sendMessage("Esse comando só pode ser executado por um jogador!");
            return true;
        }
        Player player = (Player) sender;
        World world = player.getWorld();

        if(world.hasStorm() && !world.isThundering()) {
            player.sendMessage(ChatColor.RED + "O tempo já está limpo!");
            return true;
        }

            world.setStorm(false);
            world.setThundering(false);
            world.setWeatherDuration(0);

            player.sendMessage(ChatColor.RED + "Você limpou o tempo em: " + world.getName() + "!");
            return true;
        }
    }

