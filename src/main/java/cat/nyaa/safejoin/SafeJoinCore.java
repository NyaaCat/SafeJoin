package cat.nyaa.safejoin;

import cat.nyaa.nyaacore.Message;
import cat.nyaa.nyaacore.utils.ClassPathUtils;
import cat.nyaa.safejoin.criteria.ICriteria;
import cat.nyaa.safejoin.util.load.ISingleton;
import cat.nyaa.safejoin.util.load.Loadable;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.List;

@Loadable
public class SafeJoinCore implements Listener, ISingleton {
    private static SafeJoinCore INSTANCE;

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

    private Location safeLocation;
    private List<ICriteria> criterias = new ArrayList<>();

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent playerJoinEvent){
        Player p = playerJoinEvent.getPlayer();
        if (criterias.stream().anyMatch(iCriteria -> iCriteria.matches(p))) {
            p.teleport(safeLocation);
            new Message(I18n.getInstance().format("message.teleport")).send(p);
        }
    }

    @Override
    public boolean load(Plugin plugin) throws Exception {
        this.criterias = loadCriterias(plugin);
        this.safeLocation = loadSafeLocation(plugin);
        return true;
    }

    private Location loadSafeLocation(Plugin plugin) {
        SafeJoinPlugin plugin1 = (SafeJoinPlugin) plugin;
        SafeJoinConfig config = plugin1.getSafeJoinConfig();
        World world = plugin.getServer().getWorld(config.getWorld());
        if (world == null){
            throw new RuntimeException("world: \"" + config.getWorld() + "\" is not existed");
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
