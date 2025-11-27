package me.exyin.partiesexp.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import me.exyin.partiesexp.PartiesExp;

public class PartiesExpReloadCommand {
  private final PartiesExp plugin;

  public PartiesExpReloadCommand(final PartiesExp plugin) {
    this.plugin = plugin;
  }

  public int run(final CommandContext<CommandSourceStack> ctx) {
    plugin.getConfigUtil().setupConfigFile();
    plugin.getMessageConfigUtil().setupConfigFile();
    plugin.getMessageUtil().sendMessage(ctx.getSource().getSender(), "success.reload");
    return Command.SINGLE_SUCCESS;
  }
}
