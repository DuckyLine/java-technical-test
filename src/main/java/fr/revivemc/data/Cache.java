package fr.revivemc.data;

public class Cache {

    // Kills and Deaths variables
    private int kills;
    private int deaths;

    /**
     * Constructor for cache
     * @param kills Number of kills
     * @param deaths Number of deaths
     */
    public  Cache(int kills, int deaths) {
        this.kills = kills;
        this.deaths = deaths;
    }

    /**
     * @return Returns the number of kills
     */
    public int getKills() {
        return (kills);
    }

    /**
     * @return Returns the number of deaths
     */
    public int getDeaths() {
        return (deaths);
    }

    // Add 1 to kill count
    public void addKill() {
        kills++;
    }

    // Add 1 to death count
    public void addDeath() {
        deaths++;
    }

}
