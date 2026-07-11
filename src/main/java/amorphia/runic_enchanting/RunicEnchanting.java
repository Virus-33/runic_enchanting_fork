package amorphia.runic_enchanting;

import amorphia.runic_enchanting.blocks.RuneBlock;
import amorphia.runic_enchanting.items.RunePatternItem;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;


@Mod("runic_enchanting")
public class RunicEnchanting {

    public static final String MODID = "runic_enchanting";

    @Mod.EventBusSubscriber(modid=MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientEvents {

        @SubscribeEvent
        public static void onItemColors(RegisterColorHandlersEvent.Item event) {
            RunePatternItem.ITEMS.forEach(item -> {
                event.register((stack, tintIndex) ->
                        tintIndex == 1 ? RuneColours.BLACKSTONE.getColor() : -1, item);
            });

            RunePatternItem.ITEMS.forEach(item -> {
                event.register((stack, tintIndex) ->
                        tintIndex == 1 ? RuneColours.BLACKSTONE.getColor() : -1, item);
            });
        }

        @SubscribeEvent
        public static void onBlockColors(RegisterColorHandlersEvent.Block event) {
            RuneBlock.BLOCKS.forEach(block -> {
                event.register((state, world, pos, tintIndex) -> {
                    return tintIndex == 0 ? block.getColor().getColor() : -1;
                }, block);
            });
        }
    }

    public RunicEnchanting(@NotNull FMLJavaModLoadingContext context) {

        var modBus = context.getModEventBus();
    }

    public static ResourceLocation identify(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
