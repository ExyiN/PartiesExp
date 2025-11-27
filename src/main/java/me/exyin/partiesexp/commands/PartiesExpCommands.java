package me.exyin.partiesexp.commands;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import me.exyin.partiesexp.PartiesExp;
import org.bukkit.entity.Player;

public class PartiesExpCommands {
  private final PartiesExp plugin;

  public PartiesExpCommands(final PartiesExp plugin) {
    this.plugin = plugin;
  }

  public LiteralCommandNode<CommandSourceStack> constructCommand(final String commandName) {
    final PartiesExpGiveCommand partiesExpGiveCommand = new PartiesExpGiveCommand(plugin);
    final PartiesExpReloadCommand partiesExpReloadCommand = new PartiesExpReloadCommand(plugin);
    return Commands.literal(commandName)
            .requires(commandSourceStack -> commandSourceStack.getSender().hasPermission("partiesexp.use"))
            .then(Commands.literal("give")
                    .then(Commands.argument("player", StringArgumentType.word())
                            .suggests((ctx, builder) -> {
                              plugin.getServer().getOnlinePlayers().stream().map(Player::getName)
                                      .filter(player -> player.toLowerCase().startsWith(builder.getRemainingLowerCase()))
                                      .forEach(builder::suggest);
                              return builder.buildFuture();
                            })
                            .then(Commands.argument("amount", DoubleArgumentType.doubleArg())
                                    .executes(partiesExpGiveCommand::run)
                            )
                    )
            )
            .then(Commands.literal("reload")
                    .executes(partiesExpReloadCommand::run)
            )
            .build();
  }
}
