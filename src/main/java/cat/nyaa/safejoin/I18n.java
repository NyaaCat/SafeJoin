package cat.nyaa.safejoin;

import cat.nyaa.nyaacore.LanguageRepository;
import cat.nyaa.safejoin.util.load.ISingleton;
import cat.nyaa.safejoin.util.load.Loadable;
import org.bukkit.plugin.Plugin;

@Loadable
public class I18n extends LanguageRepository implements ISingleton {
    private static I18n INSTANCE;
    private I18n(){
    }

    public static I18n getInstance(){
        if (INSTANCE == null){
            synchronized (I18n.class){
                INSTANCE = new I18n();
            }
        }
        return INSTANCE;
    }

    private Plugin plugin;

    public static String format(String template, Object... args){
        return getInstance().getFormatted(template, args);
    }

    @Override
    protected Plugin getPlugin() {
        return plugin;
    }

    @Override
    protected String getLanguage() {
        return ((SafeJoinPlugin) plugin).getSafeJoinConfig().getLanguage();
    }

    @Override
    public boolean load(Plugin plugin) throws Exception {
        this.plugin = plugin;
        this.load();
        return true;
    }

    @Override
    public boolean unload(Plugin pLugin) throws Exception {
        return true;
    }
}
