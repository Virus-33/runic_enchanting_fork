package amorphia.runic_enchanting;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;


@Mod("runic_enchanting")
public class RunicEnchanting {

    public static final String modid = "runic_enchanting";

    public RunicEnchanting(@NotNull FMLJavaModLoadingContext context) {

        var modBus = context.getModEventBus();
    }

    public static ResourceLocation identify(String path) {
        return ResourceLocation.fromNamespaceAndPath(modid, path);
    }
}
