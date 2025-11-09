package dzwdz.chat_heads.mixin;

import dzwdz.chat_heads.ChatHeads;
import net.minecraft.client.gui.GuiChat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(GuiChat.class)
public class GuiChatMixin {
    @ModifyArg(
            method = "mouseClicked",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiNewChat;getChatComponent(II)Lnet/minecraft/util/text/ITextComponent;",
                    ordinal = 0
            ),
            index = 0
    )
    private int correctClickPosition(int mouseX) {
        return mouseX - ChatHeads.CHAT_OFFSET;
    }

    @ModifyArg(
            method = "drawScreen",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiNewChat;getChatComponent(II)Lnet/minecraft/util/text/ITextComponent;"
            ),
            index = 0
    )
    private int correctHoverPosition(int mouseX) {
        return mouseX - ChatHeads.CHAT_OFFSET;
    }
}
