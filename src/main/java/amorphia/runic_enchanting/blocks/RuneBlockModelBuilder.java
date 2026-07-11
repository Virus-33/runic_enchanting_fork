package amorphia.runic_enchanting.blocks;

import amorphia.runic_enchanting.RuneBaseBlocks;
import amorphia.runic_enchanting.Runes;
import com.google.common.collect.Maps;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public class RuneBlockModelBuilder {

    private static final Map<ResourceLocation, Supplier<String>> MODEL_SUPPLIER_FOR_IDENTIFIER = Maps.newIdentityHashMap();

    public static void register(ResourceLocation resourceLocation, Supplier<String> modelSupplier)
    {
        MODEL_SUPPLIER_FOR_IDENTIFIER.put(resourceLocation, modelSupplier);
    }

    public static Optional<Map.Entry<ResourceLocation, Supplier<String>>> getModelSupplierForIdentifier(ResourceLocation resourceLocation)
    {
        return MODEL_SUPPLIER_FOR_IDENTIFIER.entrySet().stream().filter(entry -> entry.getKey().equals(resourceLocation)).findFirst();
    }

    public static Supplier<String> createRuneBlockModelJson(RuneBaseBlocks baseBlock, Runes rune)
    {
        return () -> "{"
                + "\"parent\": \"runic_enchanting:block/rune_block_template\","
                + "\"textures\": {"
                + "\"particle\": \"" + baseBlock.getBaseTexture() + "\","
                + "\"base\": \"" + baseBlock.getBaseTexture() + "\","
                + "\"rune\": \"" + rune.getRuneTextureIdentifier() + "\""
                + "}"
                + "}";
    }
}
