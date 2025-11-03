package com.exsl.exEssentials.learning;

import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class CustomBossBar implements Listener {

    private BossBar bossBar;

    public CustomBossBar() {
        bossBar = Bukkit.createBossBar(
                "Welcom on ExTest",
                BarColor.RED,
                BarStyle.SEGMENTED_6
        );

        bossBar.setProgress(1.0);
    }

    @EventHandler
    private void onPlayerJoinBossBar(PlayerJoinEvent e) {
        bossBar.addPlayer(e.getPlayer());
    }

}
