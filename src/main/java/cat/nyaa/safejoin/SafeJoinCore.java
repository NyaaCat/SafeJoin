package cat.nyaa.safejoin;

import cat.nyaa.nyaacore.Message;
import cat.nyaa.nyaacore.utils.ClassPathUtils;
import cat.nyaa.safejoin.criteria.ICriteria;
import cat.nyaa.safejoin.util.load.ISingleton;
import cat.nyaa.safejoin.util.load.Loadable;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.List;

@Loadable
public class SafeJoinCore implements Listener, ISingleton {
    private static SafeJoinCore INSTANCE;
    private static SafeJoinPlugin plugin;

    private SafeJoinCore(){

    }

    public static SafeJoinCore getInstance(){
        if (INSTANCE == null){
            synchronized (SafeJoinCore.class){
                if (INSTANCE == null){
                    INSTANCE = new SafeJoinCore();
                }
            }
        }
        return INSTANCE;
    }

    private List<ICriteria> criterias = new ArrayList<>();

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent playerJoinEvent){
        Player p = playerJoinEvent.getPlayer();
        if (!plugin.getSafeJoinConfig().isEnabled()){
            return;
        }
        if (p.hasPermission("safejoin.bypass")) {
            return;
        }
        NamespacedKey key = new NamespacedKey(plugin, "safejoin");
        Boolean enabled = p.getPersistentDataContainer().get(key, PersistentDataType.BOOLEAN);
        if (enabled != null && !enabled) {
            return;
        }
        if (criterias.stream().anyMatch(iCriteria -> iCriteria.matches(p))) {
            Location safeLocation = loadSafeLocation(plugin);
            if (safeLocation == null){
                return;
            }
            p.teleport(safeLocation);
            new Message(I18n.format("message.teleport")).send(p);
        }
    }

    @Override
    public boolean load(Plugin plugin) throws Exception {
        SafeJoinCore.plugin = (SafeJoinPlugin) plugin;
        this.criterias = loadCriterias(plugin);
        return true;
    }

    private Location loadSafeLocation(Plugin plugin) {
        SafeJoinPlugin plugin1 = (SafeJoinPlugin) plugin;
        SafeJoinConfig config = plugin1.getSafeJoinConfig();
        World world = plugin.getServer().getWorld(config.getWorld());
        if (world == null){
            new Message(I18n.format("message.load.invalid_location", config.getWorld(), config.getX(), config.getY(), config.getZ()))
                    .send(plugin.getServer().getConsoleSender());
            return null;
        }
        return new Location(world, config.getX(), config.getY(), config.getZ());
    }

    private List<ICriteria> loadCriterias(Plugin plugin) throws InstantiationException, IllegalAccessException, java.lang.reflect.InvocationTargetException, NoSuchMethodException {
        List<ICriteria> criterias = new ArrayList<>();
        Class<? extends ICriteria>[] classes = ClassPathUtils.scanSubclasses(plugin, "cat.nyaa.safejoin.criteria.impl", ICriteria.class);
        for (Class<? extends ICriteria> aClass : classes) {
            ICriteria iCriteria = aClass.getConstructor().newInstance();
            criterias.add(iCriteria);
        }
        return criterias;
    }

    @Override
    public boolean unload(Plugin plugin) {
        return true;
    }
}
