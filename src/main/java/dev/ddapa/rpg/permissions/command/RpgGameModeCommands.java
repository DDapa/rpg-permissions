package dev.ddapa.rpg.permissions.command;

import com.mojang.brigadier.Command;
import dev.ddapa.rpg.permissions.config.RpgPermissionsConfig;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameType;
import net.minecraftforge.event.RegisterCommandsEvent;

public final class RpgGameModeCommands {
    private RpgGameModeCommands() {}

    public static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(
            Commands.literal("rpg")
                .then(Commands.literal("gm")
                    .requires(source -> source.getEntity() instanceof ServerPlayer player
                        && RpgPermissionsConfig.isAdminOrOwner(player.getGameProfile().getName()))
                    .then(Commands.literal("survival")
                        .executes(context -> changeMode(context.getSource().getPlayerOrException(), GameType.SURVIVAL)))
                    .then(Commands.literal("creative")
                        .executes(context -> changeMode(context.getSource().getPlayerOrException(), GameType.CREATIVE)))
                )
        );

        event.getDispatcher().register(
            Commands.literal("gm")
                .requires(source -> source.getEntity() instanceof ServerPlayer player
                    && RpgPermissionsConfig.isAdminOrOwner(player.getGameProfile().getName()))
                .then(Commands.literal("s")
                    .executes(context -> changeMode(context.getSource().getPlayerOrException(), GameType.SURVIVAL)))
                .then(Commands.literal("c")
                    .executes(context -> changeMode(context.getSource().getPlayerOrException(), GameType.CREATIVE)))
        );
    }

    private static int changeMode(ServerPlayer player, GameType gameType) {
        player.setGameMode(gameType);
        return Command.SINGLE_SUCCESS;
    }
}
