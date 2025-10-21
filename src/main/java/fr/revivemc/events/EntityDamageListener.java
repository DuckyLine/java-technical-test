package fr.revivemc.events;

import fr.revivemc.scoreboard.ScoreBoard;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

public class EntityDamageListener implements Listener {

    /**
     * Function that is triggered when a player takes damage
     * @param event All information related to the event
     */
    @EventHandler
    public void onPlayerDamage(EntityDamageEvent event) {
        if (event.getEntity() instanceof Player) {
            ScoreBoard.init((Player) event.getEntity(), ((Player) event.getEntity()).getHealth() - event.getDamage());
        }
    }

}
