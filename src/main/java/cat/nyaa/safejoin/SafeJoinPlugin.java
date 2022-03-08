package cat.nyaa.safejoin;

import cat.nyaa.safejoin.util.load.SingletonLoader;
import org.bukkit.plugin.java.JavaPlugin;

public class SafeJoinPlugin extends JavaPlugin {
    private static SafeJoinPlugin plugin;
    private SafeJoinConfig config;
    private I18n i18n;
    private SafeJoinCommands safeJoinCommands;

    public SafeJoinPlugin(){
    }

    @Override
    public void onEnable(){
        SafeJoinPlugin.plugin = this;
        SingletonLoader.load(this);
        i18n = I18n.getInstance();
        safeJoinCommands = new SafeJoinCommands(this, i18n);
        plugin.getCommand("safejoin").setExecutor(safeJoinCommands);
        plugin.getServer().getPluginManager().registerEvents(SafeJoinCore.getInstance(), this);
        this.config = getSafeJoinConfig();
    }

    public SafeJoinConfig getSafeJoinConfig() {
        if (this.config == null) {
            this.config = loadConfig();
        }
        return this.config;
    }

    public SafeJoinConfig loadConfig() {
        SafeJoinConfig config = new SafeJoinConfig(plugin);
        config.load();
        return config;
    }

    public void onReload() {
        loadConfig();
    }
}