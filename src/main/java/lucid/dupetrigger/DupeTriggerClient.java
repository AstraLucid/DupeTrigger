package lucid.dupetrigger;

import lucid.dupetrigger.network.DupeTriggerPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;

public class DupeTriggerClient implements ClientModInitializer {
    public static final KeyMapping.Category DUPE_CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("dupe-trigger", "dupe_trigger")
    );

    public static KeyMapping dupeKeyMapping;
    private static boolean keyPressed = false;

    @Override
    public void onInitializeClient() {
        dupeKeyMapping = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.dupe-trigger.dupe",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_ALT,
                DUPE_CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            boolean keyDown = dupeKeyMapping.isDown();

            if (keyDown && !keyPressed) {
                if (client.player != null) {
                    ClientPlayNetworking.send(new DupeTriggerPayload());
                }
            }

            keyPressed = keyDown;
            while (dupeKeyMapping.consumeClick()) {}
        });
    }
}