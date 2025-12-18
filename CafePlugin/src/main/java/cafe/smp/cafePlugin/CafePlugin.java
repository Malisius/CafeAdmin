package cafe.smp.cafePlugin;

import org.bukkit.plugin.java.JavaPlugin;

public final class CafePlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Beginning Cafe Plugin...");
        getServer().getPluginManager().registerEvents(new CafeEventListener(), this);
        getLogger().info("Cafe Plugin has been enabled!");
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
