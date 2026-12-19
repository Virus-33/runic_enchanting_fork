package amorphia.runic_enchanting;

import amorphia.runic_enchanting.blocks.RuneBlock;
import amorphia.runic_enchanting.items.RunePatternItem;
import amorphia.runic_enchanting.recipes.RunicEnchantingShapeless;
import com.google.gson.JsonObject;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.Registry;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;


@Mod("runic_enchanting")
@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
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

    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, MODID);
    public static final RegistryObject<RecipeSerializer<RunicEnchantingShapeless>> RUNIC_ENCHANTING_SHAPELESS_SERIALIZER =
            SERIALIZERS.register("runic_enchanting_shapeless", RunicEnchanting.ShapelesssSerializer::new);

    public static class ShapelesssSerializer implements RecipeSerializer<RunicEnchantingShapeless> {
        @Override
        public RunicEnchantingShapeless fromJson(@NonNull ResourceLocation id, @NonNull JsonObject json) {
            ShapelessRecipe base = RecipeSerializer.SHAPELESS_RECIPE.fromJson(id, json);
            ResourceLocation ench = ResourceLocation.tryParse(GsonHelper.getAsString(json, "enchantment"));
            int lvl = GsonHelper.getAsInt(json, "level", 1);
            return new RunicEnchantingShapeless(base, ench, lvl);
        }

        @Override
        public RunicEnchantingShapeless fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
            ShapelessRecipe base = RecipeSerializer.SHAPELESS_RECIPE.fromNetwork(id, buf);
            ResourceLocation ench = buf.readResourceLocation();
            int lvl = buf.readInt();
            return new RunicEnchantingShapeless(base, ench, lvl);
        }

        public void toNetwork(FriendlyByteBuf buf, RunicEnchantingShapeless recipe) {
            RecipeSerializer.SHAPELESS_RECIPE.toNetwork(buf, recipe.getBase());
            buf.writeResourceLocation(recipe.getResourceLocation());
            buf.writeInt(recipe.getLevel());
        }
    }
}
