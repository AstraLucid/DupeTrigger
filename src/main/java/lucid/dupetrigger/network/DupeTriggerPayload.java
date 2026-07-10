package lucid.dupetrigger.network;

import lucid.dupetrigger.DupeTrigger;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record DupeTriggerPayload() implements CustomPacketPayload {
    public static final Identifier ID = Identifier.fromNamespaceAndPath(DupeTrigger.MOD_ID, "dupe_trigger");
    public static final CustomPacketPayload.Type<DupeTriggerPayload> TYPE = new CustomPacketPayload.Type<>(ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, DupeTriggerPayload> CODEC =
            StreamCodec.unit(new DupeTriggerPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}