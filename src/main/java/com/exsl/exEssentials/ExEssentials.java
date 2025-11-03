package com.exsl.exEssentials;

import com.exsl.exEssentials.commands.GmCommand;
import com.exsl.exEssentials.commands.PunishCommand;
import com.exsl.exEssentials.learning.GunsProject;
import com.exsl.exEssentials.learning.ThrowEggWithHoe;
import com.exsl.exEssentials.commands.WeatherCommand;
import com.exsl.exEssentials.events.RemoveCreatures;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;


public final class ExEssentials extends JavaPlugin implements Listener {


    @Override
    public void onEnable() {

        // Config files
        getConfig().options().copyDefaults();
        saveDefaultConfig();

        // Register Events
        Bukkit.getPluginManager().registerEvents(new RemoveCreatures(this), this);

        // Register Command
        getCommand("gm").setExecutor(new GmCommand());
        getCommand("weather").setExecutor(new WeatherCommand());
        getCommand("vanish").setExecutor(new WeatherCommand());
        getCommand("punish").setExecutor(new PunishCommand());

        //Learning

        // Guns Project
        //Bukkit.getPluginManager().registerEvents(new GunsProject(), this);

        // BULK
        //getCommand("creeper").setExecutor(new SpawnCreeperCommand());

        //Bukkit.getPluginManager().registerEvents(new CustomBossBar(), this);
        //Bukkit.getPluginManager().registerEvents(new LaunchFirework(), this);
        //Bukkit.getPluginManager().registerEvents(new GivePotionOnJoin(), this);
        //Bukkit.getPluginManager().registerEvents(new ThrowEggWithHoe(), this);
    }

}
