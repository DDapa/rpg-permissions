package dev.ddapa.rpg.permissions.config;

import net.minecraftforge.common.ForgeConfigSpec;
import java.util.List;
import java.util.Locale;

public final class RpgPermissionsConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> PLAYERS =
        BUILDER.comment("Обычные игроки").defineList("roles.player", List.of(), value -> value instanceof String);
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> MODERATORS =
        BUILDER.comment("Модераторы").defineList("roles.moderator", List.of(), value -> value instanceof String);
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> ADMINS =
        BUILDER.comment("Администраторы").defineList("roles.admin", List.of(), value -> value instanceof String);
    private static final ForgeConfigSpec.ConfigValue<List<? extends String>> OWNERS =
        BUILDER.comment("Владельцы сервера").defineList("roles.owner", List.of(), value -> value instanceof String);

    public static final ForgeConfigSpec SPEC = BUILDER.build();

    private RpgPermissionsConfig() {}

    public static boolean isAdminOrOwner(String playerName) {
        return contains(ADMINS.get(), playerName) || contains(OWNERS.get(), playerName);
    }

    private static boolean contains(List<? extends String> names, String playerName) {
        String normalized = playerName.toLowerCase(Locale.ROOT);
        return names.stream().anyMatch(name -> name.toLowerCase(Locale.ROOT).equals(normalized));
    }
}
