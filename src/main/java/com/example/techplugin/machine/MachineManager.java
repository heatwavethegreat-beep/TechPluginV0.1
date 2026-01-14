package com.example.techplugin.machine;

import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.*;

public class MachineManager {

    private static final Map<String, MachineDefinition> DEFINITIONS = new HashMap<>();

    public static void loadFromConfig(FileConfiguration config) {
        DEFINITIONS.clear();

        ConfigurationSection section = config.getConfigurationSection("machines");
        if (section == null)
            return;

        for (String id : section.getKeys(false)) {
            ConfigurationSection m = section.getConfigurationSection(id);
            if (m == null)
                continue;

            String itemName = m.getString("item_name", id);
            Material blockType = Material.matchMaterial(m.getString("block", "IRON_BLOCK"));

            int max = m.getInt("energy.max", 10000);
            int perTick = m.getInt("energy.per_tick", 20);
            int fuelTime = m.getInt("energy.fuel_time", 200);

            String dispName = m.getString("display.name", itemName);
            boolean visible = m.getBoolean("display.visible", true);

            MachineDefinition def = new MachineDefinition(
                    id, itemName, blockType,
                    max, perTick, fuelTime,
                    dispName, visible);

            DEFINITIONS.put(id, def);
        }
    }

    public static MachineDefinition getDefinition(String id) {
        return DEFINITIONS.get(id);
    }

    public static Collection<MachineDefinition> all() {
        return Collections.unmodifiableCollection(DEFINITIONS.values());
    }
}
