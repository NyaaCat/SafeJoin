package cat.nyaa.safejoin.util.load;

import org.bukkit.plugin.Plugin;

public interface ISingleton {
    boolean load(Plugin plugin) throws Exception;
    boolean unload(Plugin pLugin) throws Exception;
}
