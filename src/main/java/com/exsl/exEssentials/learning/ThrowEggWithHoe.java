package com.exsl.exEssentials.learning;

import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.entity.Egg;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;

public class ThrowEggWithHoe implements Listener {


    @EventHandler

    public void throwEgg(PlayerInteractEvent e) {

        Player player = e.getPlayer();

        if (e.getHand().equals(EquipmentSlot.HAND)) {
            if (e.getAction().equals(Action.RIGHT_CLICK_AIR)) {
                if (player.getInventory().getItemInMainHand() != null && player.getInventory().getItemInMainHand().getType().equals(Material.DIAMOND_HOE)) {
                    Egg egg = player.launchProjectile(Egg.class, player.getLocation().getDirection());
                    egg.setVelocity(egg.getVelocity().multiply(5));
                    player.spawnParticle(Particle.CLOUD,player.getLocation().add(0,1,0), 2 );
                }
            }
        }

    }


}
