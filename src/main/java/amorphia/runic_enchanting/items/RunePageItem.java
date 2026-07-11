package amorphia.runic_enchanting.items;

import amorphia.runic_enchanting.Runes;
import com.google.common.collect.Lists;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nullable;
import java.util.List;

public class RunePageItem extends Item {
    public static final List<RunePageItem> ITEMS = Lists.newArrayList();

    protected final Runes rune;

    public RunePageItem(Properties properties, Runes rune) {
        super(properties);
        this.rune = rune;
    }

    public Runes getRunes() {return this.rune;}

    @Override
    public boolean isFoil(@Nullable ItemStack itemStack) {return true;}
}
