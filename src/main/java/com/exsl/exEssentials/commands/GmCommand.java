package com.exsl.exEssentials.commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GmCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] args) {

        Player player = (Player) commandSender;

        if (commandSender instanceof Player) {

            if (player.hasPermission("exessentials.gamemode")) {

                if (args.length == 0) {
                    player.sendMessage(ChatColor.GREEN + "[ExEssentials] : " + ChatColor.WHITE + "Your current Game Mode is " + player.getGameMode());
                }

                if (args.length == 1) {
                    if (args[0].equalsIgnoreCase("survival") || args[0].equalsIgnoreCase("0")) {
                        player.setGameMode(GameMode.SURVIVAL);
                        player.sendMessage(ChatColor.GREEN + "[ExEssentials] : " + ChatColor.WHITE + "Your current Game Mode has been set to SURVIVAL");
                    } else if (args[0].equalsIgnoreCase("creative") || args[0].equalsIgnoreCase("1")) {
                        player.setGameMode(GameMode.CREATIVE);
                        player.sendMessage(ChatColor.GREEN + "[ExEssentials] : " + ChatColor.WHITE + "Your current Game Mode has been set to CREATIVE");
                    } else {
                        player.sendMessage(ChatColor.RED + "[ExEssentials ERROR] : " + ChatColor.WHITE + "Invalid Game mode");
                    }
                }
            } else {
                Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "[ExEssentials ERROR] : " + ChatColor.WHITE + "This command can only be run by a user.");
            }
        }

        return false;
    }
}
