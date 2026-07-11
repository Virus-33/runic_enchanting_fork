package amorphia.runic_enchanting;


import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public enum RuneBaseBlocks {
    CHISELED_STONE_BRICKS(Blocks.CHISELED_STONE_BRICKS, RunicEnchanting.identify("block/stone_bricks_rune"), RuneColours.STONE),
    CHISELED_SANDSTONE(Blocks.CHISELED_SANDSTONE, RunicEnchanting.identify("block/sandstone_rune"), RuneColours.SANDSTONE),
    CHISELED_RED_SANDSTONE(Blocks.CHISELED_RED_SANDSTONE, RunicEnchanting.identify("block/red_sandstone_rune"), RuneColours.RED_SANDSTONE),
    CHISELED_DEEPSLATE(Blocks.CHISELED_DEEPSLATE, RunicEnchanting.identify("block/deepslate_rune"), RuneColours.DEEPSLATE),
    CHISELED_POLISHED_BLACKSTONE(Blocks.CHISELED_POLISHED_BLACKSTONE, RunicEnchanting.identify("block/polished_blackstone_rune"), RuneColours.BLACKSTONE),
    CHISELED_NETHER_BRICKS(Blocks.CHISELED_NETHER_BRICKS, RunicEnchanting.identify("block/nether_bricks_rune"), RuneColours.NETHER_BRICKS),
    CHISELED_QUARTZ(Blocks.CHISELED_QUARTZ_BLOCK, RunicEnchanting.identify("block/quartz_rune"), RuneColours.QUARTZ),
    ;

    public static final RuneBaseBlocks[] VALUES_CACHE = RuneBaseBlocks.values();

    private final Block referenceBlock;
    private final ResourceLocation baseTexture;
    private final RuneColours colour;

    RuneBaseBlocks(Block referenceBlock, ResourceLocation baseTexture, RuneColours colour) {
        this.referenceBlock = referenceBlock;
        this.baseTexture = baseTexture;
        this.colour = colour;
    }

    public Block getReferenceBlock() {return this.referenceBlock;}

    public ResourceLocation getBaseTexture() {
        return this.baseTexture;
    }

    public RuneColours getColour() {return this.colour;}
}
