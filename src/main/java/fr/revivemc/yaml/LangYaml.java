package fr.revivemc.yaml;

import fr.revivemc.Main;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public class LangYaml {

    /**
     * Variable for config and values for lang
     */
    private YamlConfiguration config;
    public String title_scoreboard;
    public String kills_scoreboard;
    public String deaths_scoreboard;
    public String heart_scoreboard;
    public String name_scoreboard;

    /**
     * Function that allows you to create the folder if it does not have the default values
     * @param config_file File to create
     * @param lang_folder Folder of lang
     */
    private void createFile(File config_file, File lang_folder) {
        try {
            config_file = new File(lang_folder, "en_us.yml");

            config_file.createNewFile();
            config.set("title_scoreboard", "ReviveMC");
            config.set("kills_scoreboard", "Kills: ");
            config.set("deaths_scoreboard", "Deaths: ");
            config.set("heart_scoreboard", "Hearts: ");
            config.set("name_scoreboard", "Name: ");
            config.save(config_file);

            System.out.println("en_us.yml has been created");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * File and fill it with the basic information if it does not exist
     */
    private void loadYaml() {
        File data_folder = Main.getPlugin(Main.class).getDataFolder();
        File lang_folder = new File(data_folder, "lang");

        if (!lang_folder.exists())
            lang_folder.mkdir();

        File config_file = new File(lang_folder, Main.config_yaml.lang_file_name);
        config = YamlConfiguration.loadConfiguration(config_file);

        if (!config_file.exists())
            createFile(config_file, lang_folder);

        title_scoreboard = config.getString("title_scoreboard");
        kills_scoreboard = config.getString("kills_scoreboard");
        deaths_scoreboard = config.getString("deaths_scoreboard");
        name_scoreboard = config.getString("name_scoreboard");
        heart_scoreboard = config.getString("heart_scoreboard");
        if (title_scoreboard == null || kills_scoreboard == null || deaths_scoreboard == null
                || name_scoreboard == null || heart_scoreboard == null)
            createFile(config_file, lang_folder);
    }

    /**
     * Initialize the yaml part
     */
    public void init() {
        loadYaml();
    }

}
