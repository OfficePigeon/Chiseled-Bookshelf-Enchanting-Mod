package fun.wich.mixin;

import fun.wich.ChiseledBookshelfEnchanting;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ChiseledBookShelfBlock;
import net.minecraft.world.level.block.EnchantingTableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnchantingTableBlock.class)
public abstract class ChiseledBookshelfEnchanting_EnchantingTableBlockMixin {
	@Inject(method="isValidBookShelf", at=@At("RETURN"), cancellable=true)
	private static void AllowChiseledBookshelvesToActAsPowerProvider(Level level, BlockPos pos, BlockPos offset, CallbackInfoReturnable<Boolean> cir) {
		if (cir.getReturnValue()) return;
		BlockState state = level.getBlockState(pos.offset(offset));
		if (state.getBlock() instanceof ChiseledBookShelfBlock) {
			if (level.getBlockState(pos.offset(offset.getX() / 2, offset.getY(), offset.getZ() / 2))
					.is(BlockTags.ENCHANTMENT_POWER_TRANSMITTER)) {
				MinecraftServer server;
				ServerLevel serverLevel = null;
				if (level instanceof ServerLevel) serverLevel = (ServerLevel) level;
				else if ((server = level.getServer()) != null) serverLevel = server.getLevel(level.dimension());
				int books = 6;
				if (serverLevel != null) books = serverLevel.getGameRules().get(ChiseledBookshelfEnchanting.CHISELED_ENCHANTING_BOOKS);
				int slots = 0;
				for (BooleanProperty property : ChiseledBookShelfBlock.SLOT_OCCUPIED_PROPERTIES) {
					if (state.getValue(property)) slots++;
					if (slots >= books) {
						cir.setReturnValue(true);
						return;
					}
				}
			}
		}
	}
}