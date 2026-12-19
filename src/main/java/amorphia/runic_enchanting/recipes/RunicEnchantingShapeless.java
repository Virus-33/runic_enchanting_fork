package amorphia.runic_enchanting.recipes;

import amorphia.runic_enchanting.RunicEnchanting;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class RunicEnchantingShapeless implements Recipe<CraftingContainer> {

    private final ShapelessRecipe base;
    private final ResourceLocation enchantmentRL;
    private final int level;

    public RunicEnchantingShapeless(ShapelessRecipe base, ResourceLocation enchantmentRL, int level) {
        this.base = base;
        this.enchantmentRL = enchantmentRL;
        this.level = level;
    }

    public int getLevel() {return this.level;}
    public ShapelessRecipe getBase() {return this.base;}
    public ResourceLocation getResourceLocation() {return this.enchantmentRL;}

    private ItemStack createResult(RegistryAccess access) {
        ItemStack stack = base.getResultItem(access).copy();
        ListTag list = EnchantedBookItem.getEnchantments(stack);
        list.add(EnchantmentHelper.storeEnchantment(enchantmentRL, level));
        stack.getOrCreateTag().put(EnchantedBookItem.TAG_STORED_ENCHANTMENTS, list);
        return stack;
    }

    @Override public ItemStack getResultItem(RegistryAccess access) {return createResult(access);}
    @Override public ItemStack assemble(CraftingContainer inv, RegistryAccess access) {return createResult(access);}
    @Override public boolean matches(CraftingContainer inv, Level lvl) {return base.matches(inv, lvl);}
    @Override public boolean canCraftInDimensions(int w, int h) {return base.canCraftInDimensions(w, h);}
    @Override public NonNullList<Ingredient> getIngredients() {return base.getIngredients();}
    @Override public String getGroup() {return base.getGroup();}
    @Override public ItemStack getToastSymbol() {return base.getToastSymbol();}
    @Override public ResourceLocation getId() {return base.getId();}
    @Override public RecipeType<?> getType() {return RecipeType.CRAFTING;}
    @Override public RecipeSerializer<?> getSerializer() {return RunicEnchanting.RUNIC_ENCHANTING_SHAPELESS_SERIALIZER.get();}

}
