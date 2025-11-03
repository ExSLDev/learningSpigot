package com.exsl.exEssentials.learning;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class GivePotionOnJoin implements Listener {


    @EventHandler
    public void givePotion (PlayerJoinEvent e) {

        for (PotionEffect effect : e.getPlayer().getActivePotionEffects()) {
            e.getPlayer().removePotionEffect(effect.getType());
        }

        e.getPlayer().addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 600, 10, false, true, false));
        e.getPlayer().addPotionEffect(new PotionEffect(PotionEffectType.JUMP_BOOST, 240, 10, false, true, false));

        for (PotionEffect effect : e.getPlayer().getActivePotionEffects()) {
            e.getPlayer().sendMessage("You have this effect active " + effect.getType().getName());
        }

    }

}
