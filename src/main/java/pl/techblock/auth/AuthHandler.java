package pl.techblock.auth;

import pl.techblock.auth.hooks.*;
import java.util.UUID;

public class AuthHandler {

    private static HookCommon commonHook = null;

    public static void init(){
        JPremiumHook jPremiumHook = new JPremiumHook();
        if(jPremiumHook.init()){
            AuthAddon.getLOGGER().info("Found JPremium");
            commonHook = jPremiumHook;
            return;
        }
        AuthMeHook authMeHook = new AuthMeHook();
        if(authMeHook.init()){
            AuthAddon.getLOGGER().info("Found AuthMe");
            commonHook = authMeHook;
            return;
        }

        OpeNLoginHook opeNLoginHook = new OpeNLoginHook();
        if(opeNLoginHook.init()){
            AuthAddon.getLOGGER().info("Found OpeNLogin");
            commonHook = opeNLoginHook;
            return;
        }

        if(commonHook == null){
            AuthAddon.getLOGGER().info("Didn't find any auth plugin, starting doing... nothing");
            commonHook = new DummyHook();
        }
    }

    public static boolean isAuthed(UUID player, String playerName){
        //Couldn't find better way of doing it
        //Using ServerAboutToStartEvent doesn't work
        //and when this is called anyway plugins should be initialized
        if(commonHook == null) init();
        return commonHook.isAuthed(player, playerName);
    }
}