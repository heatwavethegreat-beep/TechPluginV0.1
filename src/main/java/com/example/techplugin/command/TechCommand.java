package com.example.techplugin.command;

import com.example.techplugin.machine.Machine;
import com.example.techplugin.machine.MachineRegistry;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TechCommand implements CommandExecutor {

    private final MachineRegistry registry;

    public TechCommand(MachineRegistry registry) {
        this.registry = registry;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Player only.");
            return true;
        }

        Player player = (Player) sender;

        if (args.length == 0 || args[0].equalsIgnoreCase("debug")) {
            Block target = player.getTargetBlockExact(5);
            if (target == null || target.getType() == Material.AIR) {
                player.sendMessage("§cLook at a block.");
                return true;
            }
            Location loc = target.getLocation();
            Machine machine = registry.get(loc);
            if (machine == null) {
                player.sendMessage("§eNo machine at that block.");
                return true;
            }

            player.sendMessage("§aMachine type: §f" + machine.getDefinition().getId());
            player.sendMessage("§aEnergy: §f" + machine.getEnergyStorage().getEnergy()
                    + " / " + machine.getEnergyStorage().getMaxEnergy());
            return true;
        }

        player.sendMessage("§eUsage: /tech debug");
        return true;
    }
}
