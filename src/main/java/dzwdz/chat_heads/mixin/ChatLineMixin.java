package dzwdz.chat_heads.mixin;

import dzwdz.chat_heads.ChatHeads;
import dzwdz.chat_heads.mixininterface.ChatLineAccessor;
import net.minecraft.client.gui.ChatLine;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.util.text.ITextComponent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;

@Mixin(ChatLine.class)
public abstract class ChatLineMixin implements ChatLineAccessor {
    @Shadow @Final
    private ITextComponent lineString;
    @Unique @Nullable
    private NetworkPlayerInfo chatheads$sender;

    @Inject(
            at = @At("TAIL"),
            method = "<init>"
    )
    public void init(CallbackInfo callbackInfo) {
        this.chatheads$sender = ChatHeads.lastSender;
        ChatHeads.lastSender = null;
    }

    @Override
    public NetworkPlayerInfo chatheads$getSender() {
        return this.chatheads$sender;
    }
}
