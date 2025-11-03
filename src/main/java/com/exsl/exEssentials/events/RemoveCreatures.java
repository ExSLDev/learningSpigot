package com.exsl.exEssentials.events;

import com.exsl.exEssentials.ExEssentials;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;

public class RemoveCreatures implements Listener {

    private ExEssentials test;

    public RemoveCreatures(ExEssentials main) {
        this.test = main;
    }

    @EventHandler
    public void onCreatureSpawn(CreatureSpawnEvent e) {

        // Get MOBS Config Boolean
        boolean creeper = test.getConfig().getBoolean("entity-spawn.creeper");
        boolean enderman = test.getConfig().getBoolean("entity-spawn.enderman");

        Entity entity = e.getEntity();


        if (entity.getType() == EntityType.CREEPER && creeper == false) {
            e.getEntity().remove();
        } else if (entity.getType() == EntityType.ENDERMAN && enderman == false) {
            e.getEntity().remove();
        }
    } 

}
