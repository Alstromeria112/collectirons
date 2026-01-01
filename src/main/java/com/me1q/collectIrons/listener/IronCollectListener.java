package com.me1q.collectIrons.listener;

import com.me1q.collectIrons.manager.PointManager;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.inventory.ItemStack;

public class IronCollectListener implements Listener {
    private final PointManager pointManager;

    public IronCollectListener(PointManager pointManager) {
        this.pointManager = pointManager;
    }

    @EventHandler
    public void onItemPickup(EntityPickupItemEvent event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        ItemStack item = event.getItem().getItemStack();
        if (item.getType() == Material.RAW_IRON) {
            int amount = item.getAmount();
            pointManager.addPoints(player.getUniqueId(), amount);
            event.setCancelled(true);
            event.getItem().remove();
            player.playSound(player.getLocation(), Sound.ENTITY_ITEM_PICKUP, 1.0f, 1.0f);
        }
    }
}
