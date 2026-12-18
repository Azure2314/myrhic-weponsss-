
package com.adc.elementalmythics;

import org.bukkit.plugin.java.JavaPlugin;

public class ElementalMythics extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Elemental Mythics has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("Elemental Mythics has been disabled!");
    }
}
