package com.exsl.exEssentials.learning;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Egg;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Fireball;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class GunsProject implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent e){
        ItemStack diamondHoe = new ItemStack(Material.DIAMOND_HOE);
        ItemMeta diamondHoeMeta= diamondHoe.getItemMeta();
        diamondHoeMeta.setDisplayName("Snowball" +ChatColor.RED + " Launcher");
        diamondHoe.setItemMeta(diamondHoeMeta);

        ItemStack ironHoe = new ItemStack(Material.IRON_HOE);
        ItemMeta ironHoeMeta= ironHoe.getItemMeta();
        ironHoeMeta.setDisplayName(ChatColor.DARK_RED + "FireBall " +ChatColor.RED + " Launcher");
        ironHoe.setItemMeta(ironHoeMeta);

        Player player = e.getPlayer();
        player.getInventory().addItem(diamondHoe);
        player.getInventory().addItem(ironHoe);

    }

    @EventHandler
    public void throwProjectile (PlayerInteractEvent e) {
        Player player = e.getPlayer();
        ItemStack playerHand = player.getInventory().getItemInMainHand();

        if (e.getHand().equals(EquipmentSlot.HAND)) {
            if (e.getAction().equals(Action.RIGHT_CLICK_AIR)){

                player.sendMessage("Right click detected");

                if (playerHand != null && playerHand.hasItemMeta() && playerHand.getItemMeta().hasDisplayName()) {

                    String name = playerHand.getItemMeta().getDisplayName();

                    if (name.equals("Snowball" + ChatColor.RED + " Launcher") && playerHand.getType().equals(Material.DIAMOND_HOE)) {
                        player.launchProjectile(Egg.class);
                    }

                    if (name.equals(ChatColor.DARK_RED + "FireBall " + ChatColor.RED + " Launcher") && playerHand.getType().equals(Material.IRON_HOE)) {
                        player.launchProjectile(Fireball.class);
                    }
                }

            }
        }
    }

    @EventHandler
    public void onProjectileGrass (ProjectileHitEvent e){

        if (e.getEntity() instanceof Egg) {

            Block hit = e.getHitBlock();

            if (hit != null && hit.getType() == Material.GRASS_BLOCK) {
                hit.setType(Material.FARMLAND);
            }

        }
    }

}
