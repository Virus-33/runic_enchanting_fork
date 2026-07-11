package amorphia.runic_enchanting.registries;

import amorphia.runic_enchanting.RunicEnchanting;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class BlockRegister {
    private BlockRegister() {}

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, RunicEnchanting.MODID);


}
