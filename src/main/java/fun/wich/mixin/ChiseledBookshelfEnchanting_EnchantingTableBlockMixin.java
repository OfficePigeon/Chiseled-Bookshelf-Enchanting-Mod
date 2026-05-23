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
	private static void AllowChiseledBookshelvesToActAsPowerProvider(Level world, BlockPos tablePos, BlockPos providerOffset, CallbackInfoReturnable<Boolean> cir) {
		if (cir.getReturnValue()) return;
		BlockState state = world.getBlockState(tablePos.offset(providerOffset));
		if (state.getBlock() instanceof ChiseledBookShelfBlock) {
			if (world.getBlockState(tablePos.offset(providerOffset.getX() / 2, providerOffset.getY(), providerOffset.getZ() / 2))
					.is(BlockTags.ENCHANTMENT_POWER_TRANSMITTER)) {
				MinecraftServer server;
				ServerLevel serverWorld = null;
				if (world instanceof ServerLevel) serverWorld = (ServerLevel) world;
				else if ((server = world.getServer()) != null) serverWorld = server.getLevel(world.dimension());
				int chiseledEnchantingBooks = 6;
				if (serverWorld != null) {
					chiseledEnchantingBooks = serverWorld.getGameRules().get(ChiseledBookshelfEnchanting.CHISELED_ENCHANTING_BOOKS);
				}
				int slots = 0;
				for (BooleanProperty property : ChiseledBookShelfBlock.SLOT_OCCUPIED_PROPERTIES) {
					if (state.getValue(property)) slots++;
					if (slots >= chiseledEnchantingBooks) {
						cir.setReturnValue(true);
						return;
					}
				}
			}
		}
	}
}