package magicbook.sweepaddon;

import com.morphismmc.morphismlib.util.SidedLogger;
import magicbook.sweepaddon.common.CommonProxy;
import net.minecraftforge.common.ForgeVersion;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.CustomProperty;
import net.minecraftforge.fml.common.SidedProxy;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.UnknownNullability;

@Mod(modid = SweepMod.ID,
     name = SweepMod.NAME,
     version = SweepMod.VERSION,
     acceptedMinecraftVersions = '[' + ForgeVersion.mcVersion + ']',
     dependencies = "required:forge@[14.23.5.2847,);" +
                    "required-after:gtlitecore@[1.0.0,]",
     customProperties = {
            @CustomProperty(k = "license", v = "MIT"),
            @CustomProperty(k = "issueTrackerUrl", v = "https://github.com/MagicSweepy/Sweep-GTLite-Addon/issues"),
            @CustomProperty(k = "iconItem", v = "gtlitecore:gtlite_meta_item_1:1")
     })
public final class SweepMod {

    public static final String ID = SweepModTags.MOD_ID;
    public static final String NAME = SweepModTags.MOD_NAME;
    public static final String VERSION = SweepModTags.MOD_VERSION;

    public static final Logger LOGGER = new SidedLogger(ID);

    @SidedProxy(modId = ID,
                clientSide = "magicbook.sweepaddon.client.ClientProxy",
                serverSide = "magicbook.sweepaddon.common.CommonProxy")
    public static @UnknownNullability CommonProxy proxy;

}
