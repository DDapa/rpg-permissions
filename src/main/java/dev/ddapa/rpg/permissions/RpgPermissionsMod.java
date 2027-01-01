package dev.ddapa.rpg.permissions;

import dev.ddapa.rpg.permissions.command.RpgGameModeCommands;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;

@Mod(RpgPermissionsMod.MOD_ID)
public class RpgPermissionsMod {
    public static final String MOD_ID = "rpg_permissions";

    public RpgPermissionsMod() {
        MinecraftForge.EVENT_BUS.addListener(RpgGameModeCommands::onRegisterCommands);
    }
}
