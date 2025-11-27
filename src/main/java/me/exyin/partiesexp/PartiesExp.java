package me.exyin.partiesexp;

import com.alessiodp.parties.api.Parties;
import com.alessiodp.parties.api.interfaces.PartiesAPI;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import lombok.Getter;
import me.exyin.partiesexp.commands.PartiesExpCommands;
import me.exyin.partiesexp.utils.ConfigUtil;
import me.exyin.partiesexp.utils.MessageConfigUtil;
import me.exyin.partiesexp.utils.MessageUtil;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public final class PartiesExp extends JavaPlugin {
  private PartiesAPI partiesAPI;
  private ConfigUtil configUtil;
  private MessageConfigUtil messageConfigUtil;
  private MessageUtil messageUtil;

  @Override
  public void onEnable() {
    if (getServer().getPluginManager().getPlugin("Parties") != null && getServer().getPluginManager().isPluginEnabled("Parties")) {
      partiesAPI = Parties.getApi();
      getLogger().info("Hooked into Parties.");
    }
    configUtil = new ConfigUtil(this);
    messageConfigUtil = new MessageConfigUtil(this);
    messageUtil = new MessageUtil(this);
    registerCommands();
  }

  private void registerCommands() {
    final PartiesExpCommands partiesExpCommands = new PartiesExpCommands(this);
    getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, commands -> {
      commands.registrar()
              .register(partiesExpCommands.constructCommand(configUtil.getString("commands.partyexp.command", "partyexp")));
      configUtil.getStringList("commands.partyexp.aliases").forEach(alias -> commands.registrar()
              .register(partiesExpCommands.constructCommand(alias)));
    });
  }
}
