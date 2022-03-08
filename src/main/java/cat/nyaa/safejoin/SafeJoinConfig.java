package cat.nyaa.safejoin;

import cat.nyaa.nyaacore.configuration.PluginConfigure;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public class SafeJoinConfig extends PluginConfigure {
    private Plugin plugin;

    public SafeJoinConfig(Plugin plugin){
        this.plugin = plugin;
    }

    @Serializable
    private String language;
    @Serializable
    private boolean enabled = false;
    @Serializable(name = "safeLocation.world")
    private String world;
    @Serializable(name = "safeLocation.x")
    private double x;
    @Serializable(name = "safeLocation.y")
    private double y;
    @Serializable(name = "safeLocation.z")
    private double z;

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getWorld() {
        return world;
    }

    public void setWorld(String world) {
        this.world = world;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getZ() {
        return z;
    }

    public void setZ(double z) {
        this.z = z;
    }

    @Override
    protected JavaPlugin getPlugin() {
        return (JavaPlugin) plugin;
    }
}
