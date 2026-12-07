package net.azisaba.lobby.service;

import net.azisaba.azisabaachievements.api.Key;
import net.azisaba.azisabaachievements.api.achievement.AchievementData;
import net.azisaba.azisabaachievements.api.achievement.AchievementManager;
import net.azisaba.azisabaachievements.api.achievement.StatType;

import java.util.concurrent.CompletableFuture;

public final class AchievementRegistration {
    private AchievementRegistration() {}

    public static CompletableFuture<AchievementData> createCounterAchievement(
            AchievementManager manager, Key key, long threshold, int points
    ) {
        // AzisabaAchievements migrates v1 progress to a counter with the same key as the achievement.
        return manager.getStat(key)
                .thenCompose(existing -> existing
                        .map(CompletableFuture::completedFuture)
                        .orElseGet(() -> manager.createStat(key, StatType.COUNTER)))
                .thenCompose(stat -> {
                    if (stat.getType() != StatType.COUNTER) {
                        return CompletableFuture.failedFuture(
                                new IllegalStateException("Expected a counter stat for " + key));
                    }
                    return manager.createAchievement(key, key, threshold, points);
                });
    }
}
