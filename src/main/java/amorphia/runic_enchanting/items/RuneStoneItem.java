package amorphia.runic_enchanting.items;

import amorphia.runic_enchanting.Runes;
import net.minecraft.world.item.Item;

public class RuneStoneItem extends Item {
    protected final Runes rune;

    public RuneStoneItem(Properties properties, Runes rune) {
        super(properties);
        this.rune = rune;
    }

    public Runes getRune() {return this.rune;}
}
