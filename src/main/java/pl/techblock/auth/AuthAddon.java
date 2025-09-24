package pl.techblock.auth;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pl.techblock.auth.commands.DebugPackets;

@Mod("authaddon")
public class AuthAddon {

    private static final Logger logger = LogManager.getLogger();

    public AuthAddon(FMLJavaModLoadingContext context) {
        MinecraftForge.EVENT_BUS.addListener(this::onRegisterCommandEvent);
        Config.readConfig();
    }

    @SubscribeEvent
    public void onRegisterCommandEvent(RegisterCommandsEvent event) {
        new DebugPackets(event.getDispatcher());
    }

    public static Logger getLOGGER() {
        return logger;
    }
}