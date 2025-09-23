package pl.techblock.auth.hooks;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.UUID;

public class AuthMeHook implements HookCommon {
    
    Object playerCacheObject = null;
    
    @Override
    public boolean init() {
        try {
            Class<?> bukkitClass = Class.forName("org.bukkit.Bukkit");
            Method serverBukkitMethod = bukkitClass.getDeclaredMethod("getServer");
            Object serverBukkitInstance = serverBukkitMethod.invoke(bukkitClass);
            Method pluginMangerMethod = serverBukkitInstance.getClass().getDeclaredMethod("getPluginManager");
            Object pluginManagerInstance = pluginMangerMethod.invoke(serverBukkitInstance);
            Method getPluginMethod = pluginManagerInstance.getClass().getDeclaredMethod("getPlugin", String.class);

            Object authMePlugin = getPluginMethod.invoke(pluginManagerInstance, "AuthMe");

            Field injectorField = authMePlugin.getClass().getDeclaredField("injector");
            injectorField.setAccessible(true);
            Object injector = injectorField.get(authMePlugin);

            Field objects = injector.getClass().getDeclaredField("objects");
            objects.setAccessible(true);

            Map<Class<?>, Object> mapa = (Map<Class<?>, Object>) objects.get(injector);

            Object authMeAPInstance = null;

            for (Map.Entry<Class<?>, Object> classObjectEntry : mapa.entrySet()) {
                if(classObjectEntry.getKey().getName().toString().equals("fr.xephi.authme.api.v3.AuthMeApi")){
                    authMeAPInstance = classObjectEntry.getValue();
                    break;
                }
            }

            Field playerCacheField = authMeAPInstance.getClass().getDeclaredField("playerCache");
            playerCacheField.setAccessible(true);
            playerCacheObject = playerCacheField.get(authMeAPInstance);
            return true;
        } catch (Exception e) {
             return false;
        }
    }

    //if this errors we can crash anyway we're blocking packets from client, will leave it in buggy state otherwise
    @Override
    public boolean isAuthed(UUID player, String playerName) {
        try {
            Method isAuthenticatedMethod = playerCacheObject.getClass().getDeclaredMethod("isAuthenticated", String.class);
            return (boolean) isAuthenticatedMethod.invoke(playerCacheObject, playerName);
        } catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}