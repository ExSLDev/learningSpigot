package com.exsl.exEssentials.learning;

import org.bukkit.FireworkEffect;
import org.bukkit.FireworkEffect.Type;
import org.bukkit.Color;
import org.bukkit.entity.Firework;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.inventory.meta.FireworkMeta;


public class LaunchFirework implements Listener {

    public LaunchFirework() {

    }

    @EventHandler
    private void onSneak(PlayerToggleSneakEvent e) {

        Firework firework = e.getPlayer().getWorld().spawn(e.getPlayer().getLocation(), Firework.class);
        FireworkMeta meta = (FireworkMeta) firework.getFireworkMeta();
        meta.addEffect(FireworkEffect.builder().withColor(Color.AQUA).withColor(Color.BLACK).with(Type.CREEPER).withFade(Color.BLACK).withTrail().build());
        meta.setPower(2);
        firework.setFireworkMeta(meta);

    }

}
