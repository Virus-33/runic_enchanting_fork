package amorphia.runic_enchanting.registries;

import amorphia.runic_enchanting.Runes;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class BannerPatternRegister {
    private BannerPatternRegister() {}

    private static final DeferredRegister<BannerPattern> BANNERS = DeferredRegister.create(Registries.BANNER_PATTERN, "runic_enchanting");

    public static void register() {
        for (Runes rune : Runes.VALUES_CACHE) {
            String registryName = rune.name();

            RegistryObject<BannerPattern> robj = BANNERS.register(registryName,
                    () -> new BannerPattern("runic_enchanting:" + registryName));
        }
    }

    public static void initClient() {}
}
