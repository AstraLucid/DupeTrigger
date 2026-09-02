package lucid.dupetrigger.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.item.ItemInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemInstance.class)
public interface ItemInstanceMixin {
	@ModifyReturnValue(method = "getMaxStackSize()I", at = @At("RETURN"))
	default int dupeTrigger$expandMaxStackSize(int vanilla) {
		return Math.max(vanilla, ((ItemInstance) this).count());
	}
}
