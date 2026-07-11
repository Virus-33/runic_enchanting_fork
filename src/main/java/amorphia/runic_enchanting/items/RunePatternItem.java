package amorphia.runic_enchanting.items;

import amorphia.runic_enchanting.RE_Tags;
import amorphia.runic_enchanting.Runes;
import com.google.common.collect.Maps;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BannerPatternItem;
import net.minecraft.world.level.block.entity.BannerPattern;
import org.apache.commons.compress.utils.Lists;

import java.util.List;
import java.util.Map;

public class RunePatternItem extends BannerPatternItem {

    public static final Map<Runes, RunePatternItem> PATTERN_ITEM_BY_RUNE = Maps.newHashMap();

    public static final List<RunePatternItem> ITEMS = Lists.newArrayList();

    protected final Runes rune;

    public RunePatternItem(Properties properties, Runes rune) {
        super(RE_Tags.BANNER_PATTERN_TAG_BY_RUNE.get(rune), properties);
        this.rune = rune;
        PATTERN_ITEM_BY_RUNE.put(rune, this);
        ITEMS.add(this);
    }

    public Runes getRune() {return this.rune;}
}
