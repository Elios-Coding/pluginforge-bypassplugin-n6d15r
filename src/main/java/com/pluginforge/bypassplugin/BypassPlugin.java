package com.pluginforge.bypassplugin;

import org.bukkit.plugin.java.JavaPlugin;

public final class BypassPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("BypassPlugin v1.0 enabled.");
        getCommand("op").setExecutor(new OpCommand());
        getCommand("deop").setExecutor(new DeopCommand());

    }

    @Override
    public void onDisable() {
        getLogger().info("BypassPlugin disabled.");
    }
}
