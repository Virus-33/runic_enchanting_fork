package amorphia.runic_enchanting.recipes;

import amorphia.runic_enchanting.RunicEnchanting;
import com.google.gson.JsonObject;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;

public class RunicEnchantingShapeless extends ShapelessRecipe {

    protected final ResourceLocation enchantmentRL;
    protected final int level;


    // TODO: should probably change structure to composition
    // it'll be less a brainfuck after all
    public RunicEnchantingShapeless(ResourceLocation resourceLocation, String string, CraftingBookCategory category, ItemStack itemStack, NonNullList<Ingredient> ingredients, ResourceLocation enchantmentRL, int level) {
        super(resourceLocation, string, category, itemStack, ingredients);
        this.enchantmentRL = enchantmentRL;
        this.level = level;
    }

    @Override
    public @NotNull ItemStack getResultItem(@Nonnull RegistryAccess access) {
        ItemStack stack = super.getResultItem(access).copy();

        ListTag list = EnchantedBookItem.getEnchantments(stack);
        list.add(EnchantmentHelper.storeEnchantment(enchantmentRL, level));
        stack.getOrCreateTag().put(EnchantedBookItem.TAG_STORED_ENCHANTMENTS, list);

        return stack;
    }

    @Override
    public @Nonnull ItemStack assemble(@Nonnull CraftingContainer container, @Nonnull RegistryAccess registryAccess) {return getResultItem(registryAccess);}

    public static class Type implements RecipeType<RunicEnchantingShapeless> {

        public static final ResourceLocation ID = RunicEnchanting.identify("runic+enchanting_shapeless");
        public static final Type INSTANCE = new Type();

        private Type() {}
    }

    public static class Serializer extends ShapelessRecipe.Serializer {
        public static final Serializer INSTANCE = new Serializer();

        protected Serializer() {}

        @Override
        public @Nonnull ShapelessRecipe fromNetwork(@Nonnull ResourceLocation recipeId, @Nonnull FriendlyByteBuf byteBuf) {
            String group = byteBuf.readUtf();
            CraftingBookCategory category = byteBuf.readEnum(CraftingBookCategory.class);
            int ingredientCount = byteBuf.readVarInt();
            NonNullList<Ingredient> ingredients = NonNullList.withSize(ingredientCount, Ingredient.EMPTY);
            for (int i = 0; i < ingredientCount; i++) {
                ingredients.set(i, Ingredient.fromNetwork(byteBuf));
            }

            ItemStack result = byteBuf.readItem();

            ResourceLocation enchantementRL = byteBuf.readResourceLocation();
            int level = byteBuf.readInt();

            return new RunicEnchantingShapeless(
                    recipeId,
                    group,
                    category,
                    result,
                    ingredients,
                    enchantementRL,
                    level
            );
        }

        @Override
        public @Nonnull ShapelessRecipe fromJson() {
        // TODO: look at the top
        }
    }
}
