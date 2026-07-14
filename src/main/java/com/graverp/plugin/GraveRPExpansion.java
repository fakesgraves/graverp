package com.graverp.plugin;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.ChatColor;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

public class GraveRPExpansion extends PlaceholderExpansion {

    private final GraveRP plugin;

    public GraveRPExpansion(GraveRP plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getIdentifier() {
        // Итоговый плейсхолдер: %graverp_<ключ>%
        return "graverp";
    }

    @Override
    public String getAuthor() {
        return "GraveRP";
    }

    @Override
    public String getVersion() {
        return plugin.getDescription().getVersion();
    }

    /**
     * persist() = true - плейсхолдер не будет выгружен при /papi reload
     */
    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public boolean canRegister() {
        return true;
    }

    @Override
    public String onPlaceholderRequest(Player player, String params) {
        if (player == null) {
            return "";
        }

        ConfigurationSection section = plugin.getConfig().getConfigurationSection("placeholders." + params);
        if (section == null) {
            return "";
        }

        boolean hasPack = plugin.getPackStatus(player).hasPack();

        String value = hasPack
                ? section.getString("has_pack", "")
                : section.getString("no_pack", "");

        if (value == null) {
            value = "";
        }

        return ChatColor.translateAlternateColorCodes('&', value);
    }
}
