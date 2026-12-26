package com.mobabsorb.network;

import com.mobabsorb.client.ClientPacketHandler;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.event.network.CustomPayloadEvent;

import java.util.UUID;

/** Сервер -> клиенты: кукла игрока в облике моба проигрывает анимацию (сейчас: замах звукового удара вардена). */
public final class MorphAnimPacket {
    /** Номер события моба Warden: начало звукового удара. */
    public static final byte SONIC_BOOM = 62;

    public final UUID player;
    public final byte event;

    public MorphAnimPacket(UUID player, byte event) {
        this.player = player;
        this.event = event;
    }

    public static void encode(MorphAnimPacket msg, FriendlyByteBuf buf) {
        buf.writeUUID(msg.player);
        buf.writeByte(msg.event);
    }

    public static MorphAnimPacket decode(FriendlyByteBuf buf) {
        UUID id = buf.readUUID();
        byte event = buf.readByte();
        return new MorphAnimPacket(id, event);
    }

    public static void handle(MorphAnimPacket msg, CustomPayloadEvent.Context ctx) {
        ClientPacketHandler.onMorphAnim(msg.player, msg.event);
    }
}
