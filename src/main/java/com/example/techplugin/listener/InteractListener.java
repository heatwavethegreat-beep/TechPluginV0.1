package com.example.techplugin.listener;

import com.example.techplugin.machine.Machine;
import com.example.techplugin.machine.MachineRegistry;
import com.example.techplugin.machine.generator.GeneratorMachine;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public class InteractListener implements Listener {

    private final MachineRegistry registry;

    public InteractListener(MachineRegistry registry) {
        this.registry = registry;
    }

    @EventHandler
    public void onRightClick(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK)
            return;

        Block block = event.getClickedBlock();
        if (block == null || block.getType() == Material.AIR)
            return;

        Machine machine = registry.get(block.getLocation());
        if (machine == null)
            return;

        event.setCancelled(true);
        Player p = event.getPlayer();

        if (machine instanceof GeneratorMachine gen) {
            p.openInventory(gen.getOrCreateMenu().getInventory());
        }
    }
}
