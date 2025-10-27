package br.com.rainGuardian;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.weather.WeatherChangeEvent;

public class ListenerTempo implements Listener {

    @EventHandler
    public void onWeatherChange(WeatherChangeEvent event){
        if(event.toWeatherState() == true){
            event.setCancelled(true);

            for (Player player : event.getWorld().getPlayers()){
                player.sendMessage(ChatColor.YELLOW + "O guardião do tempo impediu a formação de tempestade!");
            }
        }
    }

}
