package com.exsl.exEssentials.commands;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class PunishCommand implements CommandExecutor {


    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {

        if (sender instanceof Player){
            Player player = (Player) sender;

            if (args.length == 2 ) {
                if (Bukkit.getPlayer(args[0]) != null) {

                    Player target = Bukkit.getPlayer(args[0]);

                    switch (args[1].toLowerCase()) {
                        case "kick":
                            target.kickPlayer(ChatColor.RED + "[ExEssentials] : " + ChatColor.WHITE + "You've been kicked out of the server.");
                            break;
                        default:
                            player.sendMessage(ChatColor.RED + "[ExEssentials ERROR] : " + ChatColor.WHITE + "You need to specify the sanction. Refer to /help.");
                            return false;
                    }

                }
            } else {
                player.sendMessage(ChatColor.RED + "[ExEssentials ERROR] : " + ChatColor.WHITE + "2 Arguments is required. Refer to /help.");
            }
        }

        return false;
    }
}
