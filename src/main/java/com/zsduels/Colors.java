package com.zsduels;

import net.md_5.bungee.api.ChatColor;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Colors {

    // Acepta "#RRGGBB" y "&#RRGGBB"
    private static final Pattern HEX = Pattern.compile("&?#([A-Fa-f0-9]{6})");
    private static final Pattern DURATION = Pattern.compile("(\\d+)\\s*([hms])");

    private Colors() {}

    public static String color(String text) {
        if (text == null) return "";
        Matcher m = HEX.matcher(text);
        StringBuilder sb = new StringBuilder();
        while (m.find()) {
            m.appendReplacement(sb, Matcher.quoteReplacement(ChatColor.of("#" + m.group(1)).toString()));
        }
        m.appendTail(sb);
        return ChatColor.translateAlternateColorCodes('&', sb.toString());
    }

    public static String strip(String text) {
        return ChatColor.stripColor(color(text));
    }

    /** Acepta "15m", "90s", "1h", "1h30m" o un número (segundos). Devuelve segundos. */
    public static long parseDuration(String text, long defSeconds) {
        if (text == null || text.trim().isEmpty()) return defSeconds;
        String t = text.trim().toLowerCase();
        try {
            if (t.matches("\\d+")) return Long.parseLong(t);
            Matcher m = DURATION.matcher(t);
            long total = 0;
            boolean found = false;
            while (m.find()) {
                found = true;
                long n = Long.parseLong(m.group(1));
                switch (m.group(2)) {
                    case "h":
                        total += n * 3600;
                        break;
                    case "m":
                        total += n * 60;
                        break;
                    default:
                        total += n;
                        break;
                }
            }
            return found ? total : defSeconds;
        } catch (NumberFormatException e) {
            return defSeconds;
        }
    }
                        }
