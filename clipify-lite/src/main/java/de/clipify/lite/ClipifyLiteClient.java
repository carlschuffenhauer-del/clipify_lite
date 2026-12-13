package de.clipify.lite;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class ClipifyLiteClient implements ClientModInitializer {
    private static KeyBinding toggleKey;
    private static KeyBinding saveKey;
    private static boolean enabled = false;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.clipify_lite.toggle",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_F8,
            KeyBinding.Category.MISC
        ));
        saveKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.clipify_lite.save",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_F9,
            KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                enabled = !enabled;
                if (client.player != null) {
                    client.player.sendMessage(
                        net.minecraft.text.Text.literal("Clipify Lite: Replay " + (enabled ? "AN" : "AUS")),
                        true
                    );
                }
            }
            while (saveKey.wasPressed()) {
                if (client.player != null) {
                    client.player.sendMessage(
                        net.minecraft.text.Text.literal(enabled
                            ? "Clipify Lite: Replay-Puffer ist noch nicht implementiert."
                            : "Clipify Lite: Erst Replay mit F8 einschalten."),
                        true
                    );
                }
            }
        });
    }
}
