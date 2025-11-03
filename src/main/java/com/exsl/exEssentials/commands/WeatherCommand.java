package com.exsl.exEssentials.commands;

import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class WeatherCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] args) {

        if (commandSender instanceof Player){

            Player player = (Player) commandSender;
            World world = player.getWorld();

            if (player.hasPermission("exessentials.weather")) {
                if (args.length == 0) {
                    player.sendMessage(ChatColor.RED + "[ExEssentials ERROR] : " + ChatColor.WHITE + "You need to specify the desired weather. Refer to /help.");
                } else if (args.length == 1) {
                    if (args[0].equalsIgnoreCase("sun") || args[0].equalsIgnoreCase("soleil")) {
                        world.setThundering(false);
                        world.setStorm(false);
                        player.sendMessage(ChatColor.GREEN + "[ExEssentials] : " + ChatColor.WHITE + "Waow it's sunny today !");
                    } else if (args[0].equalsIgnoreCase("storm") || args[0].equalsIgnoreCase("rain") || args[0].equalsIgnoreCase("pluie")) {
                        world.setThundering(false);
                        world.setStorm(true);
                        player.sendMessage(ChatColor.GREEN + "[ExEssentials] : " + ChatColor.WHITE + "Waow it's rainy today !");
                    } else if (args[0].equalsIgnoreCase("thundering") || args[0].equalsIgnoreCase("orage") || args[0].equalsIgnoreCase("foudre")) {
                        world.setThundering(true);
                        world.setStorm(true);
                        player.sendMessage(ChatColor.GREEN + "[ExEssentials] : " + ChatColor.WHITE + "Run ! There's a thunderstorm.");
                    }
                } else {
                    player.sendMessage(ChatColor.RED + "[ExEssentials ERROR] : " + ChatColor.WHITE + "More than 1 one arugment has been sent. Refer to /help.");
                }
            } else {
                player.sendMessage(ChatColor.RED + "[ExEssentials ERROR] : " + ChatColor.WHITE + "You don't have permission to use this command. Require permission: " + ChatColor.AQUA +"exessentials.weather");
            }
        } else {
            System.out.printf("This command can only be use by a Player.");
        }

        return true;
    }
}
