package cat.nyaa.safejoin;

import cat.nyaa.nyaacore.ILocalizer;
import cat.nyaa.nyaacore.Message;
import cat.nyaa.nyaacore.cmdreceiver.Arguments;
import cat.nyaa.nyaacore.cmdreceiver.BadCommandException;
import cat.nyaa.nyaacore.cmdreceiver.CommandReceiver;
import cat.nyaa.nyaacore.cmdreceiver.SubCommand;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginBase;

public class SafeJoinCommands extends CommandReceiver {
    Plugin plugin;
    public SafeJoinCommands(Plugin plugin, ILocalizer _i18n) {
        super(plugin, _i18n);
        this.plugin = plugin;
    }

    @SubCommand("set")
    public void onSet(CommandSender sender, Arguments arguments){
        if (arguments.remains() == 4){
            handleAbsoluteLocation(sender, arguments);
        }else if (arguments.remains() == 0){
            handleCurrentLocation(sender, arguments);
        }else {
            throw new BadCommandException();
        }
    }

    @SubCommand("reload")
    public void onReload(CommandSender sender, Arguments arguments){
        try {
            ((SafeJoinPlugin) plugin).onReload();
            new Message("[SafeJoinPlugin] &areloaded config.").send(sender);
        } catch (Exception e) {
            e.printStackTrace();
            new Message("[SafeJoinPlugin] &creloaded failed.").send(sender);
        }
    }

    @SubCommand("enable")
    public void onEnable(CommandSender sender, Arguments arguments){
        SafeJoinConfig safeJoinConfig = ((SafeJoinPlugin) plugin).getSafeJoinConfig();
        safeJoinConfig.setEnabled(!safeJoinConfig.isEnabled());
        safeJoinConfig.save();
        if (safeJoinConfig.isEnabled()){
            new Message("[SafeJoinPlugin] &aplugin enabled.").send(sender);
        }else {
            new Message("[SafeJoinPlugin] &cplugin disabled.").send(sender);
        }
    }

    private void handleCurrentLocation(CommandSender sender, Arguments arguments) {
        Player player = asPlayer(sender);
        Location pLocation = player.getLocation();
        Location location = new Location(player.getWorld(), pLocation.getX(), pLocation.getY(), pLocation.getZ());
        setSafeJoinLocation(location);

        msg(sender, "command.set.success", location.getWorld(), location.getX(), location.getY(), location.getZ());
    }

    private void setSafeJoinLocation(Location location) {
        SafeJoinConfig safeJoinConfig = ((SafeJoinPlugin) plugin).getSafeJoinConfig();
        safeJoinConfig.setWorld(location.getWorld().getName());
        safeJoinConfig.setX(location.getX());
        safeJoinConfig.setY(location.getY());
        safeJoinConfig.setZ(location.getZ());
        safeJoinConfig.save();
    }

    private void handleAbsoluteLocation(CommandSender sender, Arguments arguments) {
        String world = arguments.nextString();
        double x = arguments.nextDouble();
        double y = arguments.nextDouble();
        double z = arguments.nextDouble();
        Location location = new Location(plugin.getServer().getWorld(world), x, y, z);
        setSafeJoinLocation(location);
    }

    @Override
    public String getHelpPrefix() {
        return null;
    }
}
