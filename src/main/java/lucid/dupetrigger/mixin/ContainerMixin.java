package lucid.dupetrigger.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import lucid.dupetrigger.DupeTrigger;

@Mixin(Container.class)
public interface ContainerMixin {
    @ModifyReturnValue(
        method = "getMaxStackSize()I",
        at = @At("RETURN")
    )
    default int getMaxCountPerStack(int constant) {
        if (constant != 99) {
            return constant;
        }
        return DupeTrigger.MAX_STACK_SIZE;
    }

    @Inject(
        method = "getMaxStackSize(Lnet/minecraft/world/item/ItemStack;)I",
        at = @At("HEAD"),
        cancellable = true
    )
    default void dupeTrigger$unlimitedForEmptySlot(ItemStack itemStack, CallbackInfoReturnable<Integer> cir) {
        if (itemStack.isEmpty()) {
            cir.setReturnValue(((Container) this).getMaxStackSize());
        }
    }
}
