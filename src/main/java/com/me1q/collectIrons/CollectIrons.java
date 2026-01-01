package com.me1q.collectIrons;

import com.me1q.collectIrons.command.CollectIronsCommand;
import com.me1q.collectIrons.listener.IronCollectListener;
import com.me1q.collectIrons.manager.PointManager;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class CollectIrons extends JavaPlugin {

    @Override
    public void onEnable() {
        PointManager pointManager = new PointManager();
        registerListeners(pointManager);
        registerCommand(pointManager);
        getLogger().info("CollectIrons has been enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("CollectIrons has been disabled.");
    }

    private void registerCommand(PointManager pointManager) {
        CollectIronsCommand collectIronsCommand = new CollectIronsCommand(pointManager);
        PluginCommand command = getCommand("collect");
        if (command != null) {
            command.setExecutor(collectIronsCommand);
        }
    }

    private void registerListeners(PointManager pointManager) {
        getServer().getPluginManager().registerEvents(new IronCollectListener(pointManager), this);
    }
}
