package lucid.dupetrigger.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiGraphicsExtractor.class)
public class GuiGraphicsExtractorMixin {
    @Shadow @Final private Matrix3x2fStack pose;

    @Unique
    private final String[] suffixes = {"", "K", "M", "B"};

    @ModifyVariable(
            method = "itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V",
            at = @At("HEAD"),
            ordinal = 0,
            argsOnly = true
    )
    private String modifyString(String value, Font font, ItemStack itemStack, int x, int y, @Nullable String countText) {
        int count = itemStack.getCount();
        if (count <= 1) {
            return "";
        }
        int suffix = (int) Math.log10(count) / 3;
        count /= (int) Math.pow(1000, suffix);
        return count + suffixes[suffix];
    }

    @Unique
    private float scale(String s) {
        if (s.length() <= 2) {
            return 1.0f;
        }
        return 2.5f / s.length();
    }

    @Redirect(
            method = "itemCount(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Font;width(Ljava/lang/String;)I")
    )
    private int width(Font instance, String s) {
        float f = scale(s);
        return (int) (instance.width(s) * f);
    }

    @Inject(
            method = "itemCount(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Ljava/lang/String;IIIZ)V")
    )
    private void scalePose(Font font, ItemStack itemStack, int x, int y, String countText, CallbackInfo ci, @Local(ordinal = 0) String amount) {
        float f = scale(amount);
        this.pose.translate(x * (1 - f), y * (1 - f) + (1 - f) * 16);
        this.pose.scale(f);
    }
}