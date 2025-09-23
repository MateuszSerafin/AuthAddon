package pl.techblock.auth;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pl.techblock.auth.commands.DebugPackets;

@Mod("authaddon")
public class AuthAddon {

    private static final Logger logger = LogManager.getLogger();

    public AuthAddon(IEventBus modBus, ModContainer container) {
        NeoForge.EVENT_BUS.addListener(this::onRegisterCommandEvent);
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