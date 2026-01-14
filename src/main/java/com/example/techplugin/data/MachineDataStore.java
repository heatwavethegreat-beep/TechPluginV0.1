package com.example.techplugin.data;

import com.example.techplugin.machine.*;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.*;

public class MachineDataStore {

    private final File file;
    private final YamlConfiguration cfg;
    private final MachineRegistry registry;

    public MachineDataStore(File dataFolder, MachineRegistry registry) {
        this.registry = registry;
        this.file = new File(dataFolder, "machines.yml");
        this.cfg = new YamlConfiguration();
    }

    public void load() {
        if (!file.exists())
            return;
        try {
            cfg.load(file);
        } catch (Exception ignored) {
        }

        if (!cfg.isConfigurationSection("machines"))
            return;

        for (String worldName : cfg.getConfigurationSection("machines").getKeys(false)) {
            World world = Bukkit.getWorld(worldName);
            if (world == null)
                continue;

            var section = cfg.getConfigurationSection("machines." + worldName);
            if (section == null)
                continue;

            for (String key : section.getKeys(false)) {
                var locParts = key.split(",");
                int x = Integer.parseInt(locParts[0]);
                int y = Integer.parseInt(locParts[1]);
                int z = Integer.parseInt(locParts[2]);

                Location loc = new Location(world, x, y, z);

                String id = cfg.getString("machines." + worldName + "." + key + ".id");
                int energy = cfg.getInt("machines." + worldName + "." + key + ".energy", 0);

                MachineDefinition def = MachineManager.getDefinition(id);
                if (def == null)
                    continue;

                Machine m = MachineFactory.create(def, loc);
                m.getEnergyStorage().setEnergy(energy);

                registry.register(m);
            }
        }
    }

    public void save() {
        cfg.set("machines", null);

        for (Machine m : registry.all()) {
            Location loc = m.getLocation();
            if (loc.getWorld() == null)
                continue;
            String world = loc.getWorld().getName();
            String key = loc.getBlockX() + "," + loc.getBlockY() + "," + loc.getBlockZ();
            String path = "machines." + world + "." + key;

            cfg.set(path + ".id", m.getDefinition().getId());
            cfg.set(path + ".energy", m.getEnergyStorage().getEnergy());
        }

        try {
            cfg.save(file);
        } catch (IOException ignored) {
        }
    }
}
