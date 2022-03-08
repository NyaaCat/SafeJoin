package cat.nyaa.safejoin.util.load;

import cat.nyaa.nyaacore.utils.ClassPathUtils;
import org.bukkit.plugin.Plugin;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

public class SingletonLoader {
    public static Map<Class<?>, ISingleton> load(Plugin plugin){
        Map<Class<?>, ISingleton> singletonMap;
        Class<?>[] classes = ClassPathUtils.scanClassesWithAnnotations(plugin, "cat.nyaa.safejoin", Loadable.class);
        singletonMap = new HashMap<>();
        try {
            for (Class<?> loadableClasses : classes) {
                Method getInstance = loadableClasses.getDeclaredMethod("getInstance");
                ISingleton singleton = (ISingleton) getInstance.invoke(null);
                singleton.load(plugin);
            }
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
            plugin.getLogger().log(Level.SEVERE, "all Loadable must have static method getInstance()! recommended with general singleton.");
        } catch (Exception e) {
            throw new RuntimeException("exception loading ISingleton: ", e);
        }
        return singletonMap;
    }
}
