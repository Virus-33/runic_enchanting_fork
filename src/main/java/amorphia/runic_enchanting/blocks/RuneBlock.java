package amorphia.runic_enchanting.blocks;

import amorphia.runic_enchanting.RuneColours;
import amorphia.runic_enchanting.Runes;
import net.minecraft.world.level.block.Block;
import org.apache.commons.compress.utils.Lists;

import java.util.List;

public class RuneBlock extends Block {

    public static final List<RuneBlock> BLOCKS = Lists.newArrayList();

    protected final Runes rune;
    protected final RuneColours color;

    public RuneBlock(Properties p_49795_, Runes rune, RuneColours color) {
        super(p_49795_);
        this.rune = rune;
        this.color = color;
        BLOCKS.add(this);
    }

    public Runes getRune() {
        return this.rune;
    }

    public RuneColours getColor() {
        return this.color;
    }
}
