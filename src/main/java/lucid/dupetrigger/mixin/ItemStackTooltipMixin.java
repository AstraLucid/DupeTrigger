package lucid.dupetrigger.mixin;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(ItemStack.class)
public abstract class ItemStackTooltipMixin {
    @Shadow
    public abstract int getCount();

    @Inject(method = "getTooltipLines", at = @At("RETURN"))
    private void addTruncatedCountTooltip(Item.TooltipContext tooltipContext, Player player, TooltipFlag tooltipFlag, CallbackInfoReturnable<List<Component>> cir) {
        if (this.getCount() >= 1000) {
            List<Component> lines = cir.getReturnValue();
            lines.add(1, Component.literal(String.valueOf(this.getCount())).withStyle(ChatFormatting.GRAY));
        }
    }
}