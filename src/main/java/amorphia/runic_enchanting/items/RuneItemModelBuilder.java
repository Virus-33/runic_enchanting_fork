package amorphia.runic_enchanting.items;

import amorphia.runic_enchanting.Runes;
import com.google.common.collect.Maps;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public class RuneItemModelBuilder {

    private static final Map<ResourceLocation, Supplier<String>> MODEL_SUPPLIER_FOR_IDENTIFIER = Maps.newIdentityHashMap();

    public static void register(ResourceLocation resourceLocation, Supplier<String> jsonModelSupplier)
    {
        MODEL_SUPPLIER_FOR_IDENTIFIER.put(resourceLocation, jsonModelSupplier);
    }

    public static Optional<Map.Entry<ResourceLocation, Supplier<String>>> getModelSupplierForIdentifier(ResourceLocation resourceLocation)
    {
        return MODEL_SUPPLIER_FOR_IDENTIFIER.entrySet().stream().filter(entry -> entry.getKey().equals(resourceLocation)).findFirst();
    }

    public static Supplier<String> createRunePatternItemModelJson(Runes rune)
    {
        return () -> "{"
                + "\"parent\": \"minecraft:item/generated\","
                + "\"textures\": {"
                + "\"layer0\": \"runic_enchanting:item/rune_pattern_base\","
                + "\"layer1\": \"" + rune.getRuneTextureIdentifier() + "\"}"
                + "}";
    }

    public static Supplier<String> createRuneStoneItemModelJson(Runes rune)
    {
        return () -> "{"
                + "\"parent\": \"minecraft:item/generated\","
                + "\"textures\": {"
                + "\"layer0\": \"runic_enchanting:item/rune_stone_base\","
                + "\"layer1\": \"" + rune.getRuneTextureIdentifier() + "\"}"
                + "}";
    }

    public static Supplier<String> createRunePageItemModelJson(Runes rune)
    {
        return () -> "{"
                + "\"parent\": \"minecraft:item/generated\","
                + "\"textures\": {"
                + "\"layer0\": \"runic_enchanting:item/rune_sheet_base\","
                + "\"layer1\": \"" + rune.getRuneTextureIdentifier() + "\"}"
                + "}";
    }
}
