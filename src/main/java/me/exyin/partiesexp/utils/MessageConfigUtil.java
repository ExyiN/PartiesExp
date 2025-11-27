package me.exyin.partiesexp.utils;

import me.exyin.partiesexp.PartiesExp;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;

public class MessageConfigUtil {
  private final PartiesExp plugin;
  private YamlConfiguration config;

  public MessageConfigUtil(final PartiesExp plugin) {
    this.plugin = plugin;
    setupConfigFile();
  }

  public void setupConfigFile() {
    final File configFile = new File(plugin.getDataFolder(), "messages.yml");
    if (!configFile.exists()) {
      plugin.saveResource("messages.yml", false);
    }
    config = YamlConfiguration.loadConfiguration(configFile);
  }

  public String getString(final String key) {
    return config.getString(key);
  }
}
