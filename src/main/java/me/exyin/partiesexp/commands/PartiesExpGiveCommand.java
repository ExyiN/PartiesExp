package me.exyin.partiesexp.commands;

import com.alessiodp.parties.api.interfaces.Party;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import me.exyin.partiesexp.PartiesExp;
import org.bukkit.entity.Player;

public class PartiesExpGiveCommand {
  private final PartiesExp plugin;

  public PartiesExpGiveCommand(final PartiesExp plugin) {
    this.plugin = plugin;
  }

  public int run(final CommandContext<CommandSourceStack> ctx) {
    final Player target = plugin.getServer().getPlayer(ctx.getArgument("player", String.class));
    if (target == null) {
      plugin.getMessageUtil().sendMessage(ctx.getSource().getSender(), "error.player-not-found");
      return Command.SINGLE_SUCCESS;
    }
    final double amount = ctx.getArgument("amount", double.class);
    final Party party = plugin.getPartiesAPI().getPartyOfPlayer(target.getUniqueId());
    if (party == null) {
      plugin.getMessageUtil().sendMessage(ctx.getSource().getSender(), "error.not-in-party");
    } else {
      party.giveExperience(amount);
      plugin.getMessageUtil().sendMessage(ctx.getSource().getSender(), "success.exp-granted", party.getName(), amount);
    }
    return Command.SINGLE_SUCCESS;
  }
}
