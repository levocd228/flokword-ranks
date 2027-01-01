package com.flokworld.ranks.command;

import com.flokworld.ranks.Rank;
import com.flokworld.ranks.RankManager;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public class RangeCommand {
    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(
            CommandManager.literal("range")
                .then(CommandManager.argument("player", StringArgumentType.word())
                    .then(CommandManager.argument("role", StringArgumentType.word())
                        .executes(context -> {
                            String playerName = StringArgumentType.getString(context, "player");
                            String roleName = StringArgumentType.getString(context, "role");

                            ServerPlayerEntity target = context.getSource().getServer()
                                    .getPlayerManager().getPlayer(playerName);

                            if (target == null) {
                                context.getSource().sendError(Text.literal("Игрок не найден: " + playerName));
                                return 0;
                            }

                            Rank rank = Rank.fromString(roleName);
                            if (rank == null) {
                                context.getSource().sendError(Text.literal("Неизвестный ранг: " + roleName));
                                return 0;
                            }

                            RankManager.setRank(target, rank);
                            context.getSource().sendFeedback(
                                () -> Text.literal("Ранг " + rank.getDisplayName() + " выдан игроку " + playerName),
                                true
                            );
                            return 1;
                        })
                    )
                )
        );
    }
}
