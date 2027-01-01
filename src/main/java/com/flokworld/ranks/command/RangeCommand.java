package com.flokworld.ranks;

import net.minecraft.entity.player.PlayerEntity;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class RankManager {
    private static final Map<UUID, Rank> RANKS = new HashMap<>();

    public static void setRank(PlayerEntity player, Rank rank) {
        RANKS.put(player.getUuid(), rank);
    }

    public static Rank getRank(PlayerEntity player) {
        if (player.hasPermissionLevel(2)) {
            return Rank.OWNER;
        }
        return RANKS.getOrDefault(player.getUuid(), Rank.ИГРОК);
    }

    public static void removeRank(PlayerEntity player) {
        RANKS.remove(player.getUuid());
    }
}
