package com.example.techplugin.listener;

import com.example.techplugin.machine.*;
import com.example.techplugin.util.Keys;
import com.example.techplugin.machine.generator.GeneratorMachine;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class BlockListener implements Listener {

    private final MachineRegistry registry;

    public BlockListener(MachineRegistry registry) {
        this.registry = registry;
    }

    @EventHandler
    public void onPlace(BlockPlaceEvent event) {
        ItemStack item = event.getItemInHand();
        if (item == null)
            return;

        ItemMeta meta = item.getItemMeta();
        if (meta == null)
            return;

        String id = meta.getPersistentDataContainer().get(
                Keys.MACHINE_ID_KEY,
                PersistentDataType.STRING);

        if (id == null)
            return;

        MachineDefinition def = MachineManager.getDefinition(id);
        if (def == null)
            return;

        Block block = event.getBlockPlaced();
        block.setType(def.getBlockType());

        Machine machine = MachineFactory.create(def, block.getLocation());
        registry.register(machine);

        event.getPlayer().sendMessage("§aPlaced machine: §f" + id);
    }

    @EventHandler
    public void onBreak(BlockBreakEvent event) {
        Block block = event.getBlock();

        if (!registry.exists(block.getLocation()))
            return;

        Machine machine = registry.get(block.getLocation());
        if (machine != null) {
            event.setDropItems(false);
            registry.remove(block.getLocation());
            event.getPlayer().getWorld().dropItemNaturally(
                    block.getLocation(),
                    com.example.techplugin.TechPlugin.getInstance()
                            .createMachineItem(machine.getDefinition()));
            event.getPlayer().sendMessage("§aMachine recovered!");
        }

    }
}
