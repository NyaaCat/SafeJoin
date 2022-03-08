package cat.nyaa.safejoin.criteria.impl;

import cat.nyaa.safejoin.criteria.ICriteria;
import org.bukkit.entity.Player;

public class WorldBorderCriteria implements ICriteria {
    @Override
    public boolean matches(Player p) {
        return !p.getWorld().getWorldBorder().isInside(p.getLocation());
    }
}
