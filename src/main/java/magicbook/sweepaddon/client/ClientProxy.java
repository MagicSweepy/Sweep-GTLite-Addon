package magicbook.sweepaddon.client;

import magicbook.sweepaddon.common.CommonProxy;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.jetbrains.annotations.ApiStatus.Internal;

@EventBusSubscriber(Side.CLIENT)
@SideOnly(Side.CLIENT)
@Internal
public class ClientProxy extends CommonProxy {
}
