package net.mt1006.mocapcomp.emotecraft;

import io.github.kosmx.emotes.server.serializer.UniversalEmoteSerializer;
import net.mt1006.mocap.api.v1.extension.actions.MocapAction;
import net.mt1006.mocapcomp.emotecraft.actions.PlayCustomEmoteAction;
import com.zigythebird.playeranimcore.animation.Animation;
import net.mt1006.mocapcomp.emotecraft.actions.PlayEmoteAction;
import net.mt1006.mocapcomp.emotecraft.actions.StopEmoteAction;

import java.util.UUID;

public class EmotecraftEvents
{
	public static void onEmotePlay(Animation animation, float tick, UUID playerUUID)
	{
		if (MocapEmotecraftCompMod.extension.isRecordingActive())
		{
			var recordings = MocapEmotecraftCompMod.extension.findRecordingByRecordedPlayerUUID(playerUUID);
			if (recordings.isEmpty()) { return; }

			boolean isKnown = UniversalEmoteSerializer.getEmote(animation.uuid()) != null;
			MocapAction customEmote = isKnown ? null : PlayCustomEmoteAction.create(animation);
			recordings.forEach((rec) -> rec.addAction(customEmote != null ? customEmote : new PlayEmoteAction(animation)));
		}
	}

	public static void onEmoteStop(UUID emoteID, UUID playerUUID)
	{
		if (MocapEmotecraftCompMod.extension.isRecordingActive())
		{
			MocapEmotecraftCompMod.extension.findRecordingByRecordedPlayerUUID(playerUUID)
					.forEach((rec) -> rec.addAction(StopEmoteAction.INSTANCE));
		}
	}
}
