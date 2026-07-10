package lucid.dupetrigger.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.serialization.Codec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import lucid.dupetrigger.DupeTrigger;

@Mixin(ItemStack.class)
public class ItemStackMixin {
	@ModifyExpressionValue(
		method = "lambda$static$1",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/util/ExtraCodecs;intRange(II)Lcom/mojang/serialization/Codec;"
		)
	)
	private static Codec<Integer> increaseStackCountLimit(Codec<Integer> codec) {
		return ExtraCodecs.intRange(1, DupeTrigger.MAX_STACK_SIZE);
	}
}