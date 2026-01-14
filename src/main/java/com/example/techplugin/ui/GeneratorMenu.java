package com.example.techplugin.ui;

import com.example.techplugin.machine.generator.GeneratorMachine;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class GeneratorMenu implements InventoryHolder {

    private final Inventory inv;
    private final GeneratorMachine machine;

    public static final int SIZE = 54;
    public static final int FUEL_SLOT = 31;

    public GeneratorMenu(GeneratorMachine machine) {
        this.machine = machine;
        inv = Bukkit.createInventory(this, SIZE, ChatColor.DARK_GRAY + "Generator");
        update();
    }

    public void update() {
        int stored = machine.getEnergyStorage().getEnergy();
        int max = machine.getEnergyStorage().getMaxEnergy();

        ItemStack filler = createPane(Material.GRAY_STAINED_GLASS_PANE, " ");
        for (int i = 0; i < SIZE; i++) {
            inv.setItem(i, filler);
        }

        int segments = 9;
        double ratio = (double) stored / max;
        int filled = (int) Math.round(ratio * segments);

        for (int i = 0; i < segments; i++) {
            boolean full = i < filled;
            Material mat = full ? Material.LIME_STAINED_GLASS_PANE : Material.BLACK_STAINED_GLASS_PANE;
            inv.setItem(i, createEnergyPane(mat, stored, max));
        }

        inv.setItem(FUEL_SLOT, null);
    }

    private ItemStack createPane(Material mat, String name) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack createEnergyPane(Material mat, int stored, int max) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(
                ChatColor.GREEN + String.valueOf(stored) +
                        ChatColor.GRAY + "/" +
                        ChatColor.GREEN + max);
        item.setItemMeta(meta);
        return item;
    }

    public GeneratorMachine getMachine() {
        return machine;
    }

    @Override
    public Inventory getInventory() {
        return inv;
    }
}
