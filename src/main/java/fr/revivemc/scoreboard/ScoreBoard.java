package fr.revivemc.scoreboard;

import fr.revivemc.Main;
import fr.revivemc.data.Cache;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.*;

public class ScoreBoard {

    /**
     * Function for creating the scoreboard
     * @param player The player
     * @param life The life of player
     */
    public static void init(Player player, double life) {
        Scoreboard scoreboard = Bukkit.getScoreboardManager().getNewScoreboard();

        Cache cache = Main.cache.get(player.getUniqueId());

        Objective objective = scoreboard.registerNewObjective("revivemc", "dummy");
        objective.setDisplayName(Main.lang_yaml.title_scoreboard);
        objective.setDisplaySlot(DisplaySlot.SIDEBAR);

        Score line_1 = objective.getScore(Main.lang_yaml.name_scoreboard + player.getDisplayName());
        line_1.setScore(0);

        Score line_2 = objective.getScore(Main.lang_yaml.kills_scoreboard + cache.getKills());
        line_2.setScore(1);

        Score line_3 = objective.getScore(Main.lang_yaml.heart_scoreboard + life);
        line_3.setScore(2);

        Score line_4 = objective.getScore(Main.lang_yaml.deaths_scoreboard + cache.getDeaths());
        line_4.setScore(3);

        player.setScoreboard(scoreboard);
    }

}
