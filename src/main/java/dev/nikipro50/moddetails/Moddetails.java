package dev.nikipro50.moddetails;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.List;

public class Moddetails implements ModInitializer {

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("mods")
                    .executes(context -> {
                        var source = context.getSource();

                        if (!(source.getEntity() instanceof ServerPlayerEntity player)) {
                            source.sendError(Text.literal("You don't have the permission to execute that.").formatted(Formatting.RED));
                            return 0;
                        }

                        LuckPerms luckPerms = LuckPermsProvider.get();
                        User user = luckPerms.getUserManager().getUser(player.getUuid());
                        if (user == null && !user.getCachedData().getPermissionData().checkPermission("moddetials.use").asBoolean()) {
                            source.sendError(Text.literal("You don't have the permission to execute that.").formatted(Formatting.RED));
                            return 0;
                        }

                        List<ModContainer> mods = FabricLoader.getInstance().getAllMods().stream().toList();
                        MutableText text = Text.literal("Server Mods (" + mods.size() + "): ");

                        for (int i = 0; i < mods.size(); i++) {
                            ModContainer mod = mods.get(i);
                            if (mod.getMetadata().getId().equals("minecraft")) continue;

                            MutableText modText = Text.literal(mod.getMetadata().getName()).formatted(Formatting.WHITE);
                            String hover = "§cID: §f" + mod.getMetadata().getId() + "\n§cVersion: §f" + mod.getMetadata().getVersion().getFriendlyString();

                            modText.styled(s -> s.withHoverEvent(new HoverEvent.ShowText(Text.literal(hover))));
                            text.append(modText);

                            if (i < mods.size() - 1) text.append(Text.literal(", ").formatted(Formatting.GRAY));
                        }

                        source.sendFeedback(() -> text, false);
                        return 1;
                    }));
        });
    }
}
