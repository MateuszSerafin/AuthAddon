package pl.techblock.auth.hooks;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.UUID;

public class OpeNLoginHook implements HookCommon {

    private Object loginManagement = null;

    @Override
    public boolean init() {
        try {
            Class<?> bukkitClass = Class.forName("org.bukkit.Bukkit");
            Method serverBukkitMethod = bukkitClass.getDeclaredMethod("getServer");
            Object serverBukkitInstance = serverBukkitMethod.invoke(bukkitClass);
            Method pluginMangerMethod = serverBukkitInstance.getClass().getDeclaredMethod("getPluginManager");
            Object pluginManagerInstance = pluginMangerMethod.invoke(serverBukkitInstance);
            Method getPluginMethod = pluginManagerInstance.getClass().getDeclaredMethod("getPlugin", String.class);
            Object OpeNLoginPlugin = getPluginMethod.invoke(pluginManagerInstance, "OpeNLogin");
            Field loginManagement = OpeNLoginPlugin.getClass().getDeclaredField("loginManagement");
            loginManagement.setAccessible(true);
            this.loginManagement = loginManagement.get(OpeNLoginPlugin);
        } catch (Exception e){
            return false;
        }
        return true;
    }

    //if this errors we can crash anyway we're blocking packets from client, will leave it in buggy state otherwise
    @Override
    public boolean isAuthed(UUID player, String playerName) {
        try {
            Method isAuthenticatedMethod = loginManagement.getClass().getDeclaredMethod("isAuthenticated", String.class);
            return (boolean) isAuthenticatedMethod.invoke(loginManagement, playerName);
        } catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}