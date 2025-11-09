package dzwdz.chat_heads;

import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = Tags.MOD_ID, name = Tags.MOD_NAME, version = Tags.VERSION, clientSideOnly = true, acceptableRemoteVersions = "*", dependencies = "required-after:mixinbooter@[8.0,)")
public class ChatHeads {
    public static NetworkPlayerInfo lastSender;
    public static final int CHAT_OFFSET = 10;
}
