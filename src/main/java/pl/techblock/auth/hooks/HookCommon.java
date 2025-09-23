package pl.techblock.auth.hooks;

import java.util.UUID;

public interface HookCommon {
    public boolean init();
    public boolean isAuthed(UUID player, String playerName);
}