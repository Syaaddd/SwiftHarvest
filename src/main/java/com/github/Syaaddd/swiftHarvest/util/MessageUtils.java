package com.github.Syaaddd.swiftHarvest.util;

import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.command.CommandSender;

import java.util.regex.Pattern;

public class MessageUtils {

    private static final Pattern COLOR_PATTERN = Pattern.compile("&([0-9a-fk-or])");

    // `&` codes (config/messages.yml) -> Component -> legacy `§` string, so callers keep
    // working with String while `net.md_5.bungee.api.ChatColor` (deprecated for removal) is gone.
    private static final LegacyComponentSerializer AMPERSAND = LegacyComponentSerializer.legacyAmpersand();
    private static final LegacyComponentSerializer SECTION = LegacyComponentSerializer.legacySection();

    public static String colorize(String message) {
        if (message == null) return "";
        return SECTION.serialize(AMPERSAND.deserialize(message));
    }

    public static void sendMessage(CommandSender sender, String message) {
        sender.sendMessage(colorize(message));
    }

    public static void sendRawMessage(CommandSender sender, String message) {
        sender.sendMessage(message);
    }
}
