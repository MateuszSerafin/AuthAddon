package pl.techblock.auth.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import pl.techblock.auth.Config;

public class DebugPackets {

    public DebugPackets(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("DebugPackets")
                        .requires(source -> source.hasPermission(2))
                        .executes(this::changeState));
    }

    private int changeState(CommandContext<CommandSourceStack> commandSource){
        if(Config.debugPackets){
            Config.debugPackets = false;
            return 1;
        }
        Config.debugPackets = true;
        return 1;
    }
}