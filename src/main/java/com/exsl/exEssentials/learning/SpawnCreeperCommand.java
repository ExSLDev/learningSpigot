package com.exsl.exEssentials.learning;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class SpawnCreeperCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {

        Player player = (Player) commandSender;

        //Creeper creeper = (Creeper) Bukkit.getWorld((Key) player.getWorld().spawnEntity(new Location(player.getWorld(), player.getPose()), Entity.CREEPER);

        Creeper creeper = (Creeper) player.getWorld().spawnEntity(player.getLocation(), EntityType.CREEPER);
        creeper.setPowered(true);

        return false;
    }
}
