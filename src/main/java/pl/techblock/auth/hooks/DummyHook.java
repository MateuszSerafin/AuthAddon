package pl.techblock.auth.hooks;

import java.util.UUID;

//Intended to be used when no plugins found, prevents player from not being authed at all and just blocking all packets
public class DummyHook implements HookCommon {

    @Override
    public boolean init() {
        return true;
    }

    @Override
    public boolean isAuthed(UUID player, String playerName) {
        return true;
    }
}