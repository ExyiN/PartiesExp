package me.exyin.partiesexp.utils;

import me.exyin.partiesexp.PartiesExp;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;

public class MessageUtil {
  private final PartiesExp plugin;
  private final MiniMessage miniMessage;

  public MessageUtil(final PartiesExp plugin) {
    this.plugin = plugin;
    miniMessage = MiniMessage.miniMessage();
  }

  public void sendMessage(final Audience audience, final String key) {
    final String message = plugin.getMessageConfigUtil().getString(key);
    if (message == null) {
      return;
    }
    audience.sendMessage(toMiniMessageComponent(plugin.getMessageConfigUtil().getString("prefix") + message));
  }

  public void sendMessage(final Audience audience, final String key, final String partyName, final double value) {
    final String message = plugin.getMessageConfigUtil().getString(key);
    if (message == null) {
      return;
    }
    audience.sendMessage(toMiniMessageComponent(plugin.getMessageConfigUtil().getString("prefix") + String.format(message, partyName, value)));
  }

  private Component toMiniMessageComponent(final String text) {
    return miniMessage.deserialize(text);
  }
}
