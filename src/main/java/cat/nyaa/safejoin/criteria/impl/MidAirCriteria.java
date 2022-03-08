package cat.nyaa.safejoin.criteria.impl;

import cat.nyaa.safejoin.criteria.ICriteria;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;

public class MidAirCriteria implements ICriteria {
    @Override
    public boolean matches(Player p) {
        Location footLoc = p.getLocation();
        Block block = footLoc.getBlock();
        for (int i = 0; i < 10; i++) {
            if (block.getY() == 0){
                return true;
            }
            if (!block.getType().isAir() && block.getType().isSolid()){
                return false;
            }
             block = block.getRelative(BlockFace.DOWN);
        }
        return true;
    }
}
