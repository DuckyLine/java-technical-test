package fr.revivemc.yaml;

import fr.revivemc.Main;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public class ConfigYaml {

    /**
     * Variable for config and subfolder
     */
    private YamlConfiguration config;
    public String lang_file_name;

    /**
     * Create the file and fill it with the basic information if it does not exist
     */
    private void loadYaml() {
        File data_folder = Main.getPlugin(Main.class).getDataFolder();

        File config_file = new File(data_folder, "config.yml");
        config = YamlConfiguration.loadConfiguration(config_file);

        if (!config_file.exists()) {
            try {
                config_file.createNewFile();
                config.set("lang", "en_us.yml");
                config.save(config_file);

                System.out.println("config.yml has been created");
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * Initialize the yaml part
     */
    public void init() {
        loadYaml();

        lang_file_name = config.getString("lang");
    }

}
