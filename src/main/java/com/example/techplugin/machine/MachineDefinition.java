package com.example.techplugin.machine;

import org.bukkit.Material;

public class MachineDefinition {

    private final String id;
    private final String itemName;
    private final Material blockType;
    private final int maxEnergy;
    private final int perTick;
    private final int fuelTime;
    private final String displayName;
    private final boolean displayVisible;

    public MachineDefinition(
            String id,
            String itemName,
            Material blockType,
            int maxEnergy,
            int perTick,
            int fuelTime,
            String displayName,
            boolean displayVisible) {
        this.id = id;
        this.itemName = itemName;
        this.blockType = blockType;
        this.maxEnergy = maxEnergy;
        this.perTick = perTick;
        this.fuelTime = fuelTime;
        this.displayName = displayName;
        this.displayVisible = displayVisible;
    }

    public String getId() {
        return id;
    }

    public String getItemName() {
        return itemName;
    }

    public Material getBlockType() {
        return blockType;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public int getPerTick() {
        return perTick;
    }

    public int getFuelTime() {
        return fuelTime;
    }

    public String getDisplayName() {
        return displayName;
    }

    public boolean isDisplayVisible() {
        return displayVisible;
    }
}
