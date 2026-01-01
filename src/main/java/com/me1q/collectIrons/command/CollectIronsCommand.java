package com.me1q.collectIrons.command;

import com.me1q.collectIrons.core.message.MessageBuilder;
import com.me1q.collectIrons.manager.PointManager;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class CollectIronsCommand implements CommandExecutor {
    private final PointManager pointManager;

    private static final String[] SUB_COMMANDS = {"help", "current", "get"};

    public CollectIronsCommand(PointManager pointManager) {
        this.pointManager = pointManager;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(MessageBuilder.error("This command can only be executed by players."));
            return true;
        }

        if (args.length == 0) {
            showHelp(player);
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "current" -> handleCurrentCommand(player);
            case "get" -> handleGetCommand(player, args);
            default -> player.sendMessage(MessageBuilder.error("Unknown command: " + args[0]));
        }

        return true;
    }

    private void showHelp(Player player) {
        player.sendMessage(MessageBuilder.header("Collect Irons"));
        player.sendMessage("");
        player.sendMessage(MessageBuilder.info("/collect help - Show help"));
        player.sendMessage(MessageBuilder.info("/collect current - Show currently deposited iron"));
        player.sendMessage(MessageBuilder.info("/collect get - Refund the iron you've earned"));
    }

    private void handleCurrentCommand(Player player) {
        int point = pointManager.getPoints(player.getUniqueId());
        player.sendMessage(MessageBuilder.info("You have currently deposited " + point + " iron."));
    }

    private void handleGetCommand(Player player, String[] args) {
        int point = pointManager.getPoints(player.getUniqueId());
        int amount = point;

        if (args.length > 1) {
            try {
                amount = Integer.parseInt(args[1]);
                if (amount <= 0) {
                    player.sendMessage(MessageBuilder.warning("Please specify a positive number."));
                    return;
                }
                if (amount > point) {
                    player.sendMessage(MessageBuilder.warning("You don't have that much iron to refund."));
                    return;
                }
            } catch (NumberFormatException e) {
                player.sendMessage(MessageBuilder.warning("Invalid number specified."));
                return;
            }
        } else if (point <= 0) {
            player.sendMessage(MessageBuilder.warning("You have no iron to refund."));
            return;
        }

        pointManager.setPoints(player.getUniqueId(), point - amount);
        player.getInventory().addItem(new ItemStack(Material.IRON_INGOT, amount));
        player.sendMessage(MessageBuilder.success("You have refunded " + amount + " iron."));
    }
}
