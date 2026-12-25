package net.mt1006.mocapcomp.emotecraft.test;

import com.zigythebird.playeranimcore.animation.Animation;
import io.github.kosmx.emotes.api.events.client.ClientEmoteAPI;
import io.github.kosmx.emotes.api.events.client.ClientEmoteEvents;
import io.github.kosmx.emotes.server.serializer.UniversalEmoteSerializer;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/** Plays emotes like a player would, both known and unknown to the server, and checks if the actor repeats them. */
public class EmotecraftTest implements FabricClientGameTest
{
	private static final List<String> events = new CopyOnWriteArrayList<>();

	@Override public void runTest(ClientGameTestContext ctx)
	{
		ctx.runOnClient((minecraft) -> minecraft.options.pauseOnLostFocus = false);
		ClientEmoteEvents.EMOTE_PLAY.register((animation, tick, player) -> events.add(player + " plays " + animation.uuid()));
		try (TestSingleplayerContext world = ctx.worldBuilder().adjustSettings((state) -> state.setAllowCommands(true)).create())
		{
			world.getClientLevel().waitForChunksRender();
			ctx.waitTicks(40);
			UUID self = ctx.computeOnClient((minecraft) -> minecraft.player.getUUID());
			Animation emote = ctx.computeOnClient((minecraft) -> ClientEmoteAPI.clientEmoteList().stream().findFirst().orElseThrow());
			System.out.println("EC: emote " + emote.uuid() + ", known by the server: " + (UniversalEmoteSerializer.getEmote(emote.uuid()) != null));

			for (boolean known : new boolean[] {false, true})
			{
				if (known) { UniversalEmoteSerializer.SERVER_EMOTES.put(emote.uuid(), emote); }
				else { UniversalEmoteSerializer.SERVER_EMOTES.remove(emote.uuid()); UniversalEmoteSerializer.HIDDEN_SERVER_EMOTES.remove(emote.uuid()); }
				String name = known ? "server_emote" : "custom_emote";

				command(ctx, world, "mocap settings recording start_instantly true");
				command(ctx, world, "mocap recording start");
				ctx.waitTicks(10);
				boolean started = ctx.computeOnClient((minecraft) -> ClientEmoteAPI.playEmote(emote));
				check(started, "emote should start");
				ctx.waitTicks(30);
				ctx.runOnClient((minecraft) -> ClientEmoteAPI.stopEmote());
				ctx.waitTicks(10);
				command(ctx, world, "mocap recording stop");
				command(ctx, world, "mocap recording save " + name);
				command(ctx, world, "mocap misc clear_cache"); // so it has to be loaded from the file
				ctx.waitTicks(5);

				events.clear();
				command(ctx, world, "mocap playback start " + name);
				ctx.waitTicks(20);
				System.out.println("EC: " + name + " " + events + ", player is " + self);
				check(events.stream().anyMatch((e) -> !e.startsWith(self.toString()) && e.endsWith(emote.uuid().toString())), "actor should play " + name + ", got " + events);
				ctx.takeScreenshot(name);
				command(ctx, world, "mocap playback stop_all");
				ctx.waitTicks(5);
			}
		}
		System.out.println("EC: test passed");
	}

	private static void command(ClientGameTestContext ctx, TestSingleplayerContext world, String command)
	{
		world.getServer().runCommand("execute as @a[limit=1] at @s run " + command);
		ctx.waitTick();
	}

	private static void check(boolean condition, String message)
	{
		if (!condition) { throw new AssertionError("EC FAILED: " + message); }
	}
}
