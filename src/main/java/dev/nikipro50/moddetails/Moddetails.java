package dev.nikipro50.moddetails;

import dev.nikipro50.moddetails.commands.ModCommandRegister;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Moddetails implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("moddetails");

    @Override
    public void onInitialize() {
        if (FabricLoader.getInstance().isModLoaded("luckperms")) {
            LOGGER.info("LuckPerms detected! Registering /mods command.");

            CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
                ModCommandRegister.registerServerCommand(dispatcher);
            });
        } else {
            LOGGER.warn("LuckPerms NOT found. Server-side commands for ModDetails are disabled");
        }
    }
}
