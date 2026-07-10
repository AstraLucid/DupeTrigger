package lucid.dupetrigger.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.Container;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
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
}
