package com.example.techplugin.machine;

import com.example.techplugin.energy.EnergyStorage;
import com.example.techplugin.machine.generator.GeneratorMachine;
import org.bukkit.Location;

public class MachineFactory {

    public static Machine create(MachineDefinition def, Location loc) {
        EnergyStorage storage = new EnergyStorage(def.getMaxEnergy());
        return new GeneratorMachine(loc, def, storage);
    }
}
