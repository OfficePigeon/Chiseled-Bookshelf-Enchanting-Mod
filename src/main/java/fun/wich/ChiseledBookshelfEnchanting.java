package fun.wich;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.util.Identifier;
import net.minecraft.world.rule.GameRule;
import net.minecraft.world.rule.GameRuleCategory;

public class ChiseledBookshelfEnchanting implements ModInitializer {
	public static final String MOD_ID = "wich";
	public static final GameRule<Integer> CHISELED_ENCHANTING_BOOKS = GameRuleBuilder.forInteger(6).category(GameRuleCategory.MISC).range(0, 6).buildAndRegister(Identifier.of(MOD_ID, "chiseled_enchanting_books"));
	@Override
	public void onInitialize() { }
}