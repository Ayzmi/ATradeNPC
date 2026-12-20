package io.github.Ayzmi.aTradeNpc.command;

import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.bukkit.command.CommandSender;

import java.util.List;
import java.util.Locale;

final class CommandUtil {

    private CommandUtil() {
    }

    /**
     * Who runs the command: always the sender that triggered it. The executor of
     * {@code /execute as <player> run ...} may be a different, more privileged player,
     * so it must never replace the sender for permission checks or identity.
     */
    static CommandSender actor(CommandSourceStack stack) {
        return stack.getSender();
    }

    /** Brigadier passes no argument for a bare "/cmd "; treat it as one empty argument. */
    static String[] completionArgs(String[] args) {
        return args.length == 0 ? new String[]{""} : args;
    }

    static List<String> filter(List<String> options, String prefix) {
        String p = prefix.toLowerCase(Locale.ROOT);
        return options.stream().filter(o -> o.toLowerCase(Locale.ROOT).startsWith(p)).distinct().toList();
    }
}
