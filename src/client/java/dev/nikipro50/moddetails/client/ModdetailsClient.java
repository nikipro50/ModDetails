package dev.nikipro50.moddetails.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.Person;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.List;
import java.util.stream.Collectors;

public class ModdetailsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            LiteralArgumentBuilder<FabricClientCommandSource> command = ClientCommandManager.literal("clientmods")
                    .executes(context -> {
                        List<ModContainer> mods = FabricLoader.getInstance().getAllMods().stream().toList();
                        MutableText message = Text.literal("Client Mods (" + mods.size() + "): ").formatted(Formatting.AQUA);

                        for (int i = 0; i < mods.size(); i++) {
                            ModContainer mod = mods.get(i);

                            String name = mod.getMetadata().getName();
                            String version = mod.getMetadata().getVersion().getFriendlyString();
                            String authors = mod.getMetadata().getAuthors().stream()
                                    .map(Person::getName).collect(Collectors.joining(", "));

                            MutableText modText = Text.literal(name).formatted(Formatting.WHITE);
                            String hoverContent = """
                                    §7Version: %s
                                    §7Authors: %s
                                    """.formatted(version, authors.isEmpty() ? "None" : authors);

                            modText.styled(s -> s.withHoverEvent(new HoverEvent.ShowText(Text.literal(hoverContent))));
                            message.append(modText);

                            if (i < mods.size() - 1) {
                                message.append(Text.literal(", ")).formatted(Formatting.GRAY);
                            }
                        }

                        context.getSource().sendFeedback(message);
                        return 1;
                    });

            LiteralCommandNode<FabricClientCommandSource> node = dispatcher.register(command);
            dispatcher.register(ClientCommandManager.literal("cmods").redirect(node));
        });
    }
}
