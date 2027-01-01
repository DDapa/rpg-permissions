package dev.ddapa.rpg.permissions;

import dev.ddapa.rpg.permissions.command.RpgGameModeCommands;
import dev.ddapa.rpg.permissions.config.RpgPermissionsConfig;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod(RpgPermissionsMod.MOD_ID)
public class RpgPermissionsMod {
    public static final String MOD_ID = "rpg_permissions";

    public RpgPermissionsMod() {
        ModLoadingContext.get().registerConfig(
            ModConfig.Type.SERVER,
            RpgPermissionsConfig.SPEC,
            "rpg-permissions.toml"
        );
        MinecraftForge.EVENT_BUS.addListener(RpgGameModeCommands::onRegisterCommands);
    }
}
