package pl.techblock.auth.hooks;

import pl.techblock.auth.AuthAddon;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Optional;
import java.util.UUID;

public class JPremiumHook implements HookCommon {

    private Object jPremiumPlayerManager = null;

    @Override
    public boolean init() {
        try {
            Class<?> bukkitClass = Class.forName("org.bukkit.Bukkit");
            Method serverBukkitMethod = bukkitClass.getDeclaredMethod("getServer");
            Object serverBukkitInstance = serverBukkitMethod.invoke(bukkitClass);
            Method pluginMangerMethod = serverBukkitInstance.getClass().getDeclaredMethod("getPluginManager");
            Object pluginManagerInstance = pluginMangerMethod.invoke(serverBukkitInstance);
            Method getPluginMethod = pluginManagerInstance.getClass().getDeclaredMethod("getPlugin", String.class);
            Object JPremiumPlugin = getPluginMethod.invoke(pluginManagerInstance, "JPremium");
            Field playerMgr = JPremiumPlugin.getClass().getDeclaredField("e");
            playerMgr.setAccessible(true);
            this.jPremiumPlayerManager = playerMgr.get(JPremiumPlugin);
        } catch (Exception e){
            return false;
        }
        return true;
    }

    //if this errors we can crash anyway we're blocking packets from client, will leave it in buggy state otherwise
    @Override
    public boolean isAuthed(UUID player, String playerName) {
        try {
            Method getPlayerInstance = this.jPremiumPlayerManager.getClass().getDeclaredMethod("a", UUID.class);
            Optional<Object> playerOptional = (Optional<Object>) getPlayerInstance.invoke(this.jPremiumPlayerManager, player);

            if (playerOptional.isEmpty()) {
                AuthAddon.getLOGGER().warn("Requested player is empty but that shouldn't happen, issue with jpremium ({})", player.toString());
                return false;
            }

            Object playerObject = playerOptional.get();

            Method getPlayerIsAuthed = playerObject.getClass().getDeclaredMethod("b");
            String technicallyEnum = String.valueOf(getPlayerIsAuthed.invoke(playerObject));

            return technicallyEnum.equals("PREMIUM") || technicallyEnum.equals("LOGGED");
        } catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}