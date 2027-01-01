package com.flokworld.ranks;

import com.flokworld.ranks.command.RangeCommand;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;

public class FlokWorldRanks implements ModInitializer {
    public static final String MOD_ID = "flokworldranks";

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            RangeCommand.register(dispatcher);
        });

        ServerMessageEvents.CHAT_MESSAGE.register((message, sender, params) -> {
            Rank rank = RankManager.getRank(sender);
            MutableText prefix = Text.literal("[")
                    .append(Text.literal(rank.getDisplayName())
                            .setStyle(Style.EMPTY.withColor(rank.getTextColor())))
                    .append(Text.literal("] "))
                    .setStyle(Style.EMPTY.withColor(rank.getFormatting()));

            return prefix.append(message.getContent());
        });
    }
}
