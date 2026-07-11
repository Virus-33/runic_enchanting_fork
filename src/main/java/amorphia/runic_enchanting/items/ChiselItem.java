package amorphia.runic_enchanting.items;

import amorphia.runic_enchanting.Runes;
import com.google.common.collect.Maps;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Vanishable;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import org.jetbrains.annotations.Nullable;

import javax.annotation.Nonnull;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class ChiselItem extends Item implements Vanishable {

    protected static Map<Block, Map<Runes, BlockState>> BLOCKSTATES_FOR_RUNE = Maps.newHashMap();

    public static void addBlockstateForRune(Block baseblock, Runes rune, BlockState blockState) {
         if (!BLOCKSTATES_FOR_RUNE.containsKey(baseblock)) {BLOCKSTATES_FOR_RUNE.put(baseblock, new HashMap<>());}

         Map<Runes, BlockState> rune_blockstates = BLOCKSTATES_FOR_RUNE.get(baseblock);
         rune_blockstates.put(rune, blockState);
    }

    public ChiselItem(Properties properties)
    {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level world, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("runic_enchanting.tooltip.chalk.crafting_description"));
    }

    @Override
    @Nonnull
    public InteractionResult useOn(UseOnContext context)
    {
        Level world = context.getLevel();
        BlockPos blockPos = context.getClickedPos();
        BlockState blockState = world.getBlockState(blockPos);
        Player player = context.getPlayer();

        if (player != null && player.getMainHandItem().getItem() instanceof ChiselItem &&
                player.getOffhandItem().getItem() instanceof RunePatternItem patternItem &&
                BLOCKSTATES_FOR_RUNE.containsKey(blockState.getBlock()))
        {
            BlockState runeBlockState = BLOCKSTATES_FOR_RUNE.get(blockState.getBlock()).get(patternItem.getRune());
            if (runeBlockState != null)
            {
                world.playSound(player, blockPos, SoundEvents.VILLAGER_WORK_TOOLSMITH, SoundSource.BLOCKS, 1.0f, 1.0f);

                if (!world.isClientSide)
                {
                    world.setBlock(blockPos, runeBlockState, 3);
                    world.gameEvent(GameEvent.BLOCK_CHANGE, blockPos, GameEvent.Context.of(player, runeBlockState));
                    context.getItemInHand().hurtAndBreak(1, player, p -> p.broadcastBreakEvent(context.getHand()));
                }
                return InteractionResult.sidedSuccess(world.isClientSide);
            }
        }

        return InteractionResult.PASS;
    }
}
