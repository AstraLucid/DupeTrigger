package lucid.dupetrigger;

import lucid.dupetrigger.network.DupeTriggerPayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DupeTrigger implements ModInitializer {
	public static final String MOD_ID = "dupetrigger";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final int MAX_STACK_SIZE = 2_147_483_647;

	@Override
	public void onInitialize() {
		LOGGER.info("Duping...");

		PayloadTypeRegistry.serverboundPlay().register(DupeTriggerPayload.TYPE, DupeTriggerPayload.CODEC);

		ServerPlayNetworking.registerGlobalReceiver(DupeTriggerPayload.TYPE, (payload, context) -> {
			ServerPlayer player = context.player();
			ItemStack heldStack = player.getMainHandItem();

			if (!heldStack.isEmpty()) {
				long doubled = (long) heldStack.getCount() * 2L;
				int clamped = (int) Math.min(doubled, MAX_STACK_SIZE);
				heldStack.setCount(clamped);
			}
		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}