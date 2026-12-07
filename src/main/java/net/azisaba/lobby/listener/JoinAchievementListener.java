package net.azisaba.lobby.listener;

import net.azisaba.azisabaachievements.api.AzisabaAchievementsProvider;
import net.azisaba.azisabaachievements.api.Key;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import java.util.Calendar;
import java.util.concurrent.TimeUnit;

public class JoinAchievementListener implements Listener {
    public static final Key JOIN_KEY = Key.key("azisaba", "general/lobby/join");

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent e) {
        AzisabaAchievementsProvider.get()
                .getScheduler()
                .builder(() ->
                        AzisabaAchievementsProvider.get()
                                .getAchievementManager()
                                .addStat(e.getPlayer().getUniqueId(), JOIN_KEY, 1))
                .sync()
                .delay(2, TimeUnit.SECONDS)
                .schedule();
        Calendar calendar = Calendar.getInstance();
        boolean isNewYear = calendar.get(Calendar.MONTH) == Calendar.JANUARY && calendar.get(Calendar.DATE) == 1;
        if (isNewYear) {
            AzisabaAchievementsProvider.get()
                    .getScheduler()
                    .builder(() ->
                            AzisabaAchievementsProvider.get()
                                    .getAchievementManager()
                                    .addStat(e.getPlayer().getUniqueId(), Key.key("azisaba", "general/happy_new_year"), 1))
                    .sync()
                    .delay(1, TimeUnit.SECONDS)
                    .schedule();
        }
    }
}
