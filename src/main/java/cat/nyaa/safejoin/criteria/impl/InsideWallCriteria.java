package cat.nyaa.safejoin.criteria.impl;

import cat.nyaa.safejoin.criteria.ICriteria;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

public class InsideWallCriteria implements ICriteria {

    @Override
    public boolean matches(Player p) {
        Block block = p.getEyeLocation().getBlock();
        Material type = block.getType();
        // todo ensure this
        return type.isSolid() && type.isOccluding();
    }
}
