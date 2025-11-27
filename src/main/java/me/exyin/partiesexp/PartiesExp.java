package me.exyin.partiesexp;

import com.alessiodp.parties.api.Parties;
import com.alessiodp.parties.api.interfaces.PartiesAPI;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public final class PartiesExp extends JavaPlugin {
  private PartiesAPI partiesAPI;

  @Override
  public void onEnable() {
    if (getServer().getPluginManager().getPlugin("Parties") != null && getServer().getPluginManager().isPluginEnabled("Parties")) {
      partiesAPI = Parties.getApi();
      getLogger().info("Hooked into Parties plugin.");
    }
  }

  @Override
  public void onDisable() {
    // Plugin shutdown logic
  }
}
