package fr.revivemc.events;

import fr.revivemc.Main;
import fr.revivemc.data.Cache;
import fr.revivemc.data.wrapper.Players;
import fr.revivemc.scoreboard.ScoreBoard;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerJoinListener implements Listener {

    /**
     * Function that is triggered when a player joins
     * @param event All information related to the event
     */
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        Cache cache = Main.cache.get(player.getUniqueId());
        if (cache == null) {
            java.util.UUID uuid = player.getUniqueId();
            Main.cache.put(player.getUniqueId(), new Cache(Players.getKillByUuid(uuid), Players.getDeathByUuid(uuid)));
        }

        ScoreBoard.init(player, player.getHealth());
    }

}
