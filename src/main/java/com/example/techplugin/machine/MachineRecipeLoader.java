package com.example.techplugin.machine;

import com.example.techplugin.TechPlugin;
import com.example.techplugin.util.Keys;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.Material;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class MachineRecipeLoader {

    public static void registerRecipe(TechPlugin plugin, MachineDefinition def) {
        var cfg = plugin.getConfig();
        var sec = cfg.getConfigurationSection("machines." + def.getId() + ".recipe");
        if (sec == null)
            return;
        if (!sec.getBoolean("enabled", true))
            return;

        var shapeList = sec.getStringList("shape");
        if (shapeList.size() != 3)
            return;

        ItemStack item = new ItemStack(def.getBlockType());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(def.getItemName());
        meta.getPersistentDataContainer().set(Keys.MACHINE_ID_KEY,
                PersistentDataType.STRING, def.getId());
        item.setItemMeta(meta);

        NamespacedKey key = new NamespacedKey(plugin, def.getId().toLowerCase());
        ShapedRecipe recipe = new ShapedRecipe(key, item);

        recipe.shape(shapeList.toArray(new String[0]));

        if (sec.isConfigurationSection("ingredients")) {
            for (String ingKey : sec.getConfigurationSection("ingredients").getKeys(false)) {
                Material mat = Material.matchMaterial(
                        sec.getString("ingredients." + ingKey));
                if (mat != null) {
                    recipe.setIngredient(ingKey.charAt(0), mat);
                }
            }
        }

        Bukkit.addRecipe(recipe);
    }
}
