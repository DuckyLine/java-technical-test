package fr.revivemc.events;

import fr.revivemc.Main;
import fr.revivemc.data.Cache;
import fr.revivemc.scoreboard.ScoreBoard;
import fr.revivemc.data.wrapper.Players;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;

public class EntityDeathListener implements Listener {

    /**
     * Function that is triggered when an entity dies
     * @param event All information related to the event
     */
    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        Entity victim = event.getEntity();

        if (killer != null && victim instanceof Player) {
            Cache cache = Main.cache.get(killer.getUniqueId());
            cache.addKill();
            ScoreBoard.init(killer, killer.getHealth());
        }
        if (victim instanceof Player) {
            Cache cache = Main.cache.get(victim.getUniqueId());
            cache.addDeath();
            ScoreBoard.init((Player) victim, ((Player) victim).getHealth());
        }
    }

}
