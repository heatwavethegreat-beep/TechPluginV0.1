package com.example.techplugin;

import com.example.techplugin.data.MachineDataStore;
import com.example.techplugin.listener.*;
import com.example.techplugin.machine.*;
import com.example.techplugin.util.Keys;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.*;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

public class TechPlugin extends JavaPlugin {

    private static TechPlugin instance;

    public static TechPlugin getInstance() {
        return instance;
    }

    private MachineRegistry registry;
    private MachineDataStore dataStore;

    @Override
    public void onEnable() {
        instance = this;

        saveDefaultConfig();

        registry = new MachineRegistry();
        dataStore = new MachineDataStore(getDataFolder(), registry);

        MachineManager.loadFromConfig(getConfig()); // NEW

        dataStore.load();

        Bukkit.getPluginManager().registerEvents(new BlockListener(registry), this);
        Bukkit.getPluginManager().registerEvents(new InteractListener(registry), this);
        Bukkit.getPluginManager().registerEvents(new InventoryListener(), this);
        getCommand("tech").setExecutor(new com.example.techplugin.command.TechCommand(registry));

        registerRecipes();

        new BukkitRunnable() {
            @Override
            public void run() {
                registry.tickAll();
            }
        }.runTaskTimer(this, 1L, 1L);
    }

    @Override
    public void onDisable() {
        dataStore.save();
    }

    private void registerRecipes() {
        for (MachineDefinition def : MachineManager.all()) {
            MachineRecipeLoader.registerRecipe(this, def);
        }
    }

    public ItemStack createMachineItem(MachineDefinition def) {
        ItemStack item = new ItemStack(def.getBlockType());
        ItemMeta meta = item.getItemMeta();

        meta.setDisplayName(def.getItemName());
        meta.getPersistentDataContainer().set(
                Keys.MACHINE_ID_KEY,
                PersistentDataType.STRING,
                def.getId());
        item.setItemMeta(meta);

        return item;
    }
}
