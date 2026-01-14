package com.example.techplugin.machine.generator;

import com.example.techplugin.machine.Machine;
import com.example.techplugin.machine.MachineDefinition;
import com.example.techplugin.energy.EnergyStorage;
import com.example.techplugin.ui.GeneratorMenu;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.ArmorStand;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

public class GeneratorMachine extends Machine {

    private GeneratorMenu menu;
    private int burnTimeRemaining = 0;
    private int burnTimeTotal = 0;
    private int fuelBuffer = 0;
    private UUID nameTagId;

    public static final int FUEL_SLOT = 31;

    public GeneratorMachine(Location location, MachineDefinition def, EnergyStorage storage) {
        super(location, def, storage);
        spawnNameTag();
    }

    public void addFuel(ItemStack fuel) {
        int burn = getBurnTime(fuel.getType());
        if (burn > 0) {
            fuelBuffer += burn;
        }
    }

    @Override
    public void tick() {
        World world = location.getWorld();
        if (world == null)
            return;
        if (!world.isChunkLoaded(location.getBlockX() >> 4, location.getBlockZ() >> 4))
            return;

        if (burnTimeRemaining > 0) {
            burnTimeRemaining--;
            energyStorage.receiveEnergy(definition.getPerTick());
        } else if (fuelBuffer > 0) {
            burnTimeRemaining = fuelBuffer;
            burnTimeTotal = fuelBuffer;
            fuelBuffer = 0;
        }

        if (menu != null && !menu.getInventory().getViewers().isEmpty()) {
            menu.update();
        }

        ensureNameTag();
    }

    private int getBurnTime(Material type) {
        switch (type) {
            case COAL:
            case CHARCOAL:
                return definition.getFuelTime();
            case COAL_BLOCK:
                return definition.getFuelTime() * 10;
            case BLAZE_ROD:
                return definition.getFuelTime() * 2;
            default:
                return 0;
        }
    }

    public GeneratorMenu getOrCreateMenu() {
        if (menu == null)
            menu = new GeneratorMenu(this);
        return menu;
    }

    @Override
    public void cleanup() {
        if (nameTagId != null) {
            ArmorStand as = getArmorStand();
            if (as != null && !as.isDead())
                as.remove();
            nameTagId = null;
        }
    }

    private void spawnNameTag() {
        if (!definition.isDisplayVisible())
            return;
        if (location.getWorld() == null)
            return;

        ArmorStand stand = location.getWorld().spawn(
                location.clone().add(0.5, 1.25, 0.5),
                ArmorStand.class,
                as -> {
                    as.setInvisible(true);
                    as.setMarker(true);
                    as.setCustomNameVisible(true);
                    as.setGravity(false);
                    as.setSmall(true);
                    as.setCustomName(definition.getDisplayName());
                });

        nameTagId = stand.getUniqueId();
    }

    private void ensureNameTag() {
        if (!definition.isDisplayVisible())
            return;
        if (getArmorStand() == null)
            spawnNameTag();
    }

    private ArmorStand getArmorStand() {
        if (nameTagId == null)
            return null;
        for (World world : Bukkit.getWorlds()) {
            var entity = world.getEntity(nameTagId);
            if (entity instanceof ArmorStand)
                return (ArmorStand) entity;
        }
        return null;
    }

    public int getBurnTimeRemaining() {
        return burnTimeRemaining;
    }

    public int getBurnTimeTotal() {
        return burnTimeTotal;
    }
}
