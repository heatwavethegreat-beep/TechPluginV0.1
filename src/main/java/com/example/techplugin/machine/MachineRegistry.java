package com.example.techplugin.machine;

import org.bukkit.Location;
import java.util.*;

public class MachineRegistry {

    private final Map<String, Machine> machines = new HashMap<>();

    private String key(Location loc) {
        return loc.getWorld().getName() + ";" +
                loc.getBlockX() + ";" +
                loc.getBlockY() + ";" +
                loc.getBlockZ();
    }

    public void register(Machine m) {
        machines.put(key(m.getLocation()), m);
    }

    public Machine get(Location loc) {
        return machines.get(key(loc));
    }

    public boolean exists(Location loc) {
        return machines.containsKey(key(loc));
    }

    public void remove(Location loc) {
        Machine m = machines.remove(key(loc));
        if (m != null)
            m.cleanup();
    }

    public Collection<Machine> all() {
        return Collections.unmodifiableCollection(machines.values());
    }

    public void tickAll() {
        for (Machine m : machines.values()) {
            m.tick();
        }
    }
}
