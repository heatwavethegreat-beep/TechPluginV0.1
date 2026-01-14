package com.example.techplugin.listener;

import com.example.techplugin.ui.GeneratorMenu;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class InventoryListener implements Listener {

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {

        Inventory top = event.getView().getTopInventory();
        if (!(top.getHolder() instanceof GeneratorMenu menu))
            return;

        int slot = event.getRawSlot();

        // gui
        if (slot < top.getSize()) {

            if (slot == GeneratorMenu.FUEL_SLOT) {
                ItemStack cursor = event.getCursor();
                if (cursor != null && isFuel(cursor.getType())) {

                    // fuel acceptor
                    menu.getMachine().addFuel(cursor.clone());

                    cursor.setAmount(cursor.getAmount() - 1);
                    if (cursor.getAmount() <= 0) {
                        event.setCursor(null);
                    }

                    event.setCancelled(true);
                    return;
                }

                event.setCancelled(true);
                return;
            }

            event.setCancelled(true);
        }
    }

    private boolean isFuel(Material mat) { //!! MAKE CONFIG DRIVEN LATER !!!
        return mat == Material.COAL ||
                mat == Material.CHARCOAL ||
                mat == Material.BLAZE_ROD ||
                mat == Material.COAL_BLOCK;
    }

}
