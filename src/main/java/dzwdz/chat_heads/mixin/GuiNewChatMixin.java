package dzwdz.chat_heads.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dzwdz.chat_heads.ChatHeads;
import dzwdz.chat_heads.mixininterface.ChatLineAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ChatLine;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.text.ITextComponent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import javax.annotation.Nonnull;

@Mixin(GuiNewChat.class)
public abstract class GuiNewChatMixin {
    @Shadow
    @Final
    private Minecraft mc;

    @Unique
    private ChatLine chat_heads$drawingLine;

    @WrapOperation(
            method = "drawChat",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/ChatLine;getChatComponent()Lnet/minecraft/util/text/ITextComponent;",
                    ordinal = 0
            )
    )
    private ITextComponent getMessage(ChatLine instance, @Nonnull Operation<ITextComponent> original) {
        this.chat_heads$drawingLine = instance;
        return original.call(instance);
    }

    @WrapOperation(
            method = "drawChat",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/FontRenderer;drawStringWithShadow(Ljava/lang/String;FFI)I",
                    ordinal = 0
            )
    )
    private int render(FontRenderer instance, String text, float x, float y, int color, Operation<Integer> original) {
        NetworkPlayerInfo owner = ((ChatLineAccessor) this.chat_heads$drawingLine).chatheads$getSender();
        if (owner != null) {
            GlStateManager.color(1, 1, 1, (((color >> 24) + 256) % 256) / 255f);
            this.mc.getTextureManager().bindTexture(owner.getLocationSkin());
            // draw base layer
            Gui.drawScaledCustomSizeModalRect((int) x, (int) y, 8.0F, 8, 8, 8, 8, 8, 64, 64);
            // draw hat
            Gui.drawScaledCustomSizeModalRect((int) x, (int) y, 40.0F, 8, 8, 8, 8, 8, 64, 64);
            GlStateManager.color(1, 1, 1, 1);
        }
        return original.call(instance, text, x + ChatHeads.CHAT_OFFSET, y, color);
    }

    @Inject(
            method = "getChatWidth",
            at = @At("RETURN"),
            cancellable = true
    )
    private void fixTextOverflow(@Nonnull CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(cir.getReturnValue() + ChatHeads.CHAT_OFFSET);
    }
}
