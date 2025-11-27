package me.exyin.partiesexp.utils;

import me.exyin.partiesexp.PartiesExp;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.List;

public class ConfigUtil {
  private final PartiesExp plugin;
  private YamlConfiguration config;

  public ConfigUtil(final PartiesExp plugin) {
    this.plugin = plugin;
    setupConfigFile();
  }

  public void setupConfigFile() {
    final File configFile = new File(plugin.getDataFolder(), "config.yml");
    if (!configFile.exists()) {
      plugin.saveResource("config.yml", false);
    }
    config = YamlConfiguration.loadConfiguration(configFile);
  }

  public String getString(final String key, final String defaultValue) {
    return config.getString(key, defaultValue);
  }

  public List<String> getStringList(final String key) {
    return config.getStringList(key);
  }
}
