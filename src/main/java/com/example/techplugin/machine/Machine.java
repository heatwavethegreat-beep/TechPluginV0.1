package com.example.techplugin.machine;

import com.example.techplugin.energy.EnergyStorage;
import org.bukkit.Location;

public abstract class Machine {

    protected final Location location;
    protected final MachineDefinition definition;
    protected final EnergyStorage energyStorage;

    protected Machine(Location location, MachineDefinition definition, EnergyStorage energyStorage) {
        this.location = location;
        this.definition = definition;
        this.energyStorage = energyStorage;
    }

    public Location getLocation() {
        return location;
    }

    public MachineDefinition getDefinition() {
        return definition;
    }

    public EnergyStorage getEnergyStorage() {
        return energyStorage;
    }

    public abstract void tick();

    public abstract void cleanup();
}
