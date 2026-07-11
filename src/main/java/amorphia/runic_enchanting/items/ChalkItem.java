package amorphia.runic_enchanting.items;

import amorphia.runic_enchanting.RE_Tags;
import amorphia.runic_enchanting.Runes;
import amorphia.runic_enchanting.blocks.RuneBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Vanishable;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.wrapper.InvWrapper;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.List;

public class ChalkItem extends Item implements Vanishable {

    public ChalkItem(Properties properties) {super(properties);}

    @Override
    public void appendHoverText(ItemStack itemStack, @Nullable Level world, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("runic_enchanting.tooltip.chalk.crafting_description"));
    }

    @Override
    @Nonnull
    public InteractionResult useOn(UseOnContext context) {
        Level world = context.getLevel();
        BlockPos blockPos = context.getClickedPos();
        BlockState blockState = context.getLevel().getBlockState(blockPos);
        Player player = context.getPlayer();

        if (player != null && blockState.getBlock() instanceof RuneBlock runeBlock
                           && player.getMainHandItem().getItem() instanceof ChalkItem
                           && player.getOffhandItem().is(RE_Tags.CAN_BE_CONVERTED_TO_PATTERN))
        {
            ItemStack paper = player.getOffhandItem();
            Runes rune = runeBlock.getRune();

            RunePatternItem patternItem = RunePatternItem.PATTERN_ITEM_BY_RUNE.get(rune);
            if (patternItem != null) {

                if (!world.isClientSide) {
                    world.playSound(player, blockPos, SoundEvents.VILLAGER_WORK_CARTOGRAPHER, SoundSource.BLOCKS,
                            1.0f, 1.0f);

                    ItemStack patternStack = new ItemStack(patternItem);
                    patternStack.setCount(1);

                    paper.shrink(1);

                    if (paper.isEmpty())
                    {
                        player.setItemInHand(InteractionHand.OFF_HAND, patternStack);
                    }
                    else {
                        IItemHandler handler = new InvWrapper(player.getInventory());
                        ItemStack leftover = ItemHandlerHelper.insertItem(handler, patternStack, false);
                        if (!leftover.isEmpty()) {
                            player.drop(leftover, false);
                        }
                    }

                    world.gameEvent(GameEvent.ITEM_INTERACT_FINISH, blockPos, GameEvent.Context.of(player));
                    context.getItemInHand().hurtAndBreak(1, player, p -> p.broadcastBreakEvent(context.getHand()));

                } else {
                    world.playLocalSound(player.getX(), player.getZ(), player.getY(), SoundEvents.VILLAGER_WORK_CARTOGRAPHER, SoundSource.BLOCKS,
                            1.0f, 1.0f, false);
                }
                return  InteractionResult.sidedSuccess(world.isClientSide);
            }
        }
        return InteractionResult.PASS;
    }
}
