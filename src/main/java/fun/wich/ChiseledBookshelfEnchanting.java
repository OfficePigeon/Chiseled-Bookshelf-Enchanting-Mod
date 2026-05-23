package fun.wich;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;

public class ChiseledBookshelfEnchanting implements ModInitializer {
	public static final String MOD_ID = "wich";
	public static final GameRule<Integer> CHISELED_ENCHANTING_BOOKS = GameRuleBuilder.forInteger(6).category(GameRuleCategory.MISC).range(0, 6).buildAndRegister(Identifier.fromNamespaceAndPath(MOD_ID, "chiseled_enchanting_books"));
	@Override
	public void onInitialize() { }
}