package dev.bluebed.novauhc.api.craft;

import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.jetbrains.annotations.NotNull;

public class NovaCraft extends ShapedRecipe {
    public NovaCraft(@NotNull NamespacedKey key, @NotNull ItemStack result) {
        super(key, result);
    }

    public void register() {
        Bukkit.addRecipe(this);
    }

    public void unregister() {
        Bukkit.removeRecipe(getKey());
    }
}
