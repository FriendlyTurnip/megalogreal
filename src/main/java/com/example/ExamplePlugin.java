//TDOD TODO CHECKLISTMANLIST o7
//Class Summary
//Class	Description

//AccountHashChanged
// nodes

//		ActorDeath
//An event fired when an actor dies.
//todo pd

//		AmbientSoundChanged
//Fired when the current ambient sound changes.

//		AmbientSoundEffectCreated
//An event fired when an ambient sound effect is created.

//AnimationChanged
//An event where the Actor has changed animations.
//todo do

//AreaSoundEffectPlayed
//nodes

//		BeforeMenuRender
//nodes

//BeforeRender
//Posted at the start of every frame

//		CanvasSizeChanged
//An event posted when the canvas size might have changed.

//ChatMessage
//An event where a new chat message is received.

//ClanChannelChanged
//An event fired when the local player joins or leaves a clan channel.

//		ClanMemberJoined
//An event when a clan member joins a clan channel.

//ClanMemberLeft
//An event when a clan member leaves a channel.

//		ClientTick
//Posted every client tick (20ms).

//CommandExecuted
//An event where a command has been used in the chat.

//		DecorativeObjectDespawned
//An event where the DecorativeObject attached to a Tile is removed.

//		DecorativeObjectSpawned
//An event where a DecorativeObject is attached to a Tile.

//FakeXpDrop
//desnull

//		FocusChanged
//An event where the focus state of the client changes.

//FriendsChatMemberJoined
//desnull

//		FriendsChatMemberLeft
//desnull

//FriendsChatSync
//An event fired when a full friends chat sync happens.

//GameObjectDespawned
//An event where a GameObject on a Tile is removed.

//GameObjectSpawned
//An event where a GameObject is added to a Tile.

//GameStateChanged
//An event where the clients game state has changed.

//		GameTick
//An event called once every game tick, after all packets have processed.

//		GrandExchangeOfferChanged
//An event where a GrandExchangeOffer has been updated with new information.

//		GrandExchangeSearched
//An event where the Grand Exchange has been searched.

//		GraphicChanged
//An event where the graphic of an Actor has changed.

//GraphicsObjectCreated
//An event where a new GraphicsObject has been created.

//GroundObjectDespawned
//An event where a GroundObject on a Tile has been removed.

//		GroundObjectSpawned
//An event where a GroundObject is added to a Tile.

//HitsplatApplied
//An event called when a Hitsplat is processed on an Actor.

//		InteractingChanged
//An event called when the actor an actor is interacting with changes

//ItemContainerChanged
//An event called whenever the stack size of an Item in an ItemContainer is modified.

//		ItemDespawned
//Called when an item pile despawns from the ground.

//		ItemQuantityChanged
//Called when the quantity of an item pile changes.

//		ItemSpawned
//Called when an item pile spawns on the ground.

//		MenuEntryAdded
//An event when a new entry is added to a right-click menu.

//MenuOpened
//An event where a menu has been opened.

//MenuOptionClicked
//An event where a menu option has been clicked.

//		MenuShouldLeftClick
//Event called when the client is checking if the menu should be opened on left click.

//NameableNameChanged
//An event where a Nameable has had their name changed.

//NpcChanged
//Fires after the composition of an NPC changes.

//NpcDespawned
//An event where an NPC has despawned.

//		NpcSpawned
//An event where an NPC has spawned.

//		OverheadTextChanged
//Event fired when an actors overhead text is changed.

//		PlayerChanged
//desnull

//		PlayerDespawned
//An event where a Player has despawned.

//		PlayerMenuOptionsChanged
//desnull

//		PlayerSpawned
//An event where a Player has spawned.

//		PostAnimation
//An event posted when an Animation is loaded

//PostClientTick
//Posted at the end of each client tick (20ms)

//PostHealthBarConfig
///desnull

//		PostItemComposition
//An event called after a new ItemComposition is created and its data is initialized.

//PostMenuSort
//Posted after the menu is sorted, but before clicks are processed.

//PostObjectComposition
//An event called after a new ObjectComposition is created and its data is initialized.

//PostStructComposition
//An event called after a new StructComposition is created and its data is initialized.

//PreMapLoad
//This event is run from the maploader thread prior to the map load completing.

//ProjectileMoved
//An event called whenever a Projectile has moved towards a point.

//		RemovedFriend
//An event trigger when a player is removed from the friend or ignore list.

//ResizeableChanged
//An event where the game has changed from fixed to resizable mode or vice versa.

//		ScriptCallbackEvent
//A callback from a runelite_callback opcode in a cs2

//		ScriptPostFired
//An event that is fired after the designated script is ran

//		ScriptPreFired
//An event that is fired before the designated script is ran

//		SoundEffectPlayed
//desnull

//StatChanged
//An event where the experience, level, or boosted level of a Skill has been modified.

//		UsernameChanged
//An event where the username the client will log in with has changed.

//		VarbitChanged
//An event when a varbit or varplayer has changed.

//		VarClientIntChanged
//desnull

//		VarClientStrChanged
//desnull

//VolumeChanged
//desnull

//		WallObjectDespawned
//An event where a WallObject on a Tile has been removed.

//		WallObjectSpawned
//An event where a WallObject is added to a Tile.

//WidgetClosed
//Posted when an interface is about to be closed

//		WidgetDrag
//		Called each game cycle when a widget is being dragged.

//WidgetLoaded
//An event where a Widget has been loaded.

//WorldChanged
//Posted when the game world the client wants to connect to has changed.

//		WorldEntityDespawned
//Called when a world entity despawns

//WorldEntitySpawned
//Called when a world entity spawns This is called when the world entity spawns, but before the WorldView has been loaded.

//WorldListLoad
//Event when the world list is loaded for the world switcher

//		WorldViewLoaded
//Called when a worldview has been loaded

//		WorldViewUnloaded
//Called when a worldview has been unloaded









//TODO ADD SPECIALE NOISES YEES :)

package com.example;

import com.google.inject.Provides;
import javax.inject.Inject;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import javax.swing.text.BadLocationException;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;

import lombok.extern.slf4j.Slf4j;
import net.runelite.api.*;
import net.runelite.api.coords.WorldArea;
import net.runelite.api.coords.WorldPoint;
import net.runelite.api.events.*;
import net.runelite.api.gameval.InventoryID;
import net.runelite.api.widgets.WidgetInfo;
import net.runelite.client.RuneLite;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ClientShutdown;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.ClientToolbar;
import net.runelite.client.ui.NavigationButton;
import net.runelite.client.ui.PluginPanel;
import net.runelite.client.ui.overlay.OverlayManager;
import net.runelite.client.ui.overlay.tooltip.Tooltip;
import net.runelite.client.ui.overlay.tooltip.TooltipManager;
import net.runelite.client.util.ImageUtil;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

//import java.awt.List;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.AttributeView;
import java.util.*;
import java.util.List;

@Slf4j
@PluginDescriptor(
		name = "Example"
)
public class ExamplePlugin extends Plugin
{
	@Inject
	public Client client;

//	InventoryTracker tracker = new InventoryTracker(client);

	@Inject
//	private ExampleConfig config;
//	public ExampleConfig config;
	private ExampleConfig config;

	@Provides
	ExampleConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(ExampleConfig.class);
	}

	//https://youtu.be/xbgQ6xR9NbQ?t=5940 oops
	//https://youtu.be/xbgQ6xR9NbQ?t=5940 dammit
	@Inject
	private TooltipManager tooltipManager;

	@Inject
	private OverlayManager overlayManager;

//	@ConfigItem(
//			keyName = "logHitsplatApplied",
//			name = "Log hitsplats",
//			description = "Enable hitsplat debug output"
//	)
//	default boolean logHitsplatApplied()
//	{
//		return false;
//	}

//	@ConfigGroup("megalog")
//	public interface MegalogConfig extends Config
//	{
//		@ConfigItem(
//				keyName = "logHitsplatApplied",
//				name = "Log hitsplats",
//				description = "Enable hitsplat debug output"
//		)
//		default boolean logHitsplatApplied()
//		{
//			return false;
//		}
//	}


InventoryTracker itracker;
public static VerboseItem[] forTheGlyphins;
public  static int ftgLastIndex = 0;
public  static int ftgStartIndex = 0;
public static String forTheLogdog;


	@Override
	protected void startUp() throws Exception
	{
		log.debug("Example started!");

		fileinitinizationinator();

		initlogging();

		setuplogtab();

		setupFeedPanel();

		blog("blog here welcome to blog blog o/");

		forTheGlyphins = new  VerboseItem[9999];
		for (int i = 0; i < 9999; i++) {
			forTheGlyphins[i] = VerboseItem.initialize();
		}
		itracker = new InventoryTracker(client);

		trailOverlay = new TrailOverlay(client, walkedTiles, config);
		overlayManager.add(trailOverlay);

//	itracker.pinvNow =
//		com.example.InventoryTracker tracker;

//		previnv = new ItemContainer() {
//		}
	}

	@Override
	protected void shutDown() throws Exception
	{
		log.debug("Example stopped!");

		fileshutinator();
		endlogging();

		overlayManager.remove(trailOverlay);
		walkedTiles.clear();
	}

	@Subscribe
	public void onClientShutdown(ClientShutdown event) throws Exception
	{
		fileshutinator();
		endlogging();
	}


	@Subscribe
	public void onGameStateChanged(GameStateChanged gameStateChanged)
	{
		if (gameStateChanged.getGameState() == GameState.LOGGED_IN)
		{
//			client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", "Eggxample says " + config.greeting(), null);

			blog("GAMESTATE: LOGIN ed on wolrd " +client.getWorld() );
		}
	}

	@Subscribe
	public void onChatMessage(ChatMessage chatMessage)
	{
		String messagein = chatMessage.toString();
		blog(messagein);
	}

//	@Subscribe
//	public void
//	onItemContainerChanged(ItemContainerChanged event)
//	{
////		return;
////		String yap = "ITEM: " + event.toString();
////		blog(yap);
////		ItemContainer container = event.getItemContainer();
//////		int id = 93;
////		int id = event.getContainerId();
////		String name = "";
////		for (InventoryID inventory : InventoryID.values())
////		{
////			if (inventory.getId() == id)
////			{
////				name = inventory.name();
//////				blog(name);
////				break;
////			}
////		}
////		String bap = "ITEM: " + name;
////		blog(bap);
////
////		if(id == InventoryID.INVENTORY.getId())
////		{
////			blog("invtest");
//////			previnv = currinv;
//////			currinv = container.getItems();
////			currinv = container;
////
////			previousInventory = previnv;
////			currentInventory = currinv;
////			deltaGPT();
////			previnv = currinv;
////		}
////
////		if(id == InventoryID.BANK.getId())
////		{
//////			prevbank = currbank;
////			currbank = container;
////
////			previousInventory = prevbank;
////			currentInventory = currbank;
////			deltaGPT();
////			prevbank = currbank;
////
////		}
////
////		InventoryID inv = InventoryID.values()[event.getContainerId()];
////		String name = InventoryID.name();
////		String name = InventoryID.
//
////		String bap = event.
//	}


//	@Subscribe
//	public void onHitsplatApplied(HitsplatApplied event)
//	{
////return;
////		blog(event.toString());
////		blog(event.getActor().toString() + event.getHitsplat().toString());
//
////		String out;
////		Actor actor = event.getActor();
////		Hitsplat hitsplat = event.getHitsplat();
////		out = "NAME:" + actor.getName() + " CL:" + actor.getCombatLevel() + " AMT:" + hitsplat.getAmount();
////		blog(out);
////
////		Hitsplat splat = event.getHitsplat();
////		Actor actor = event.getActor();
////		String out;
////		String source = "";
////		String dead = "";
////
////		if (!splat.isMine()){return;}
////		if (splat.isMine()){source = "You";}
////		if (splat.isOthers()){source = source + "Someone";}
////		if (actor.getHealthRatio() == 0){dead += " Oh dear, you killed it...";}
////		if (actor.getHealthRatio() == -1){dead += " Oh dear, you broke it...";}
////
////		out = "You hit " + actor.getName() + " for " + splat.getAmount() + " damage. SPLAT!" + actor.isDead();
////		out = source + " hit " + actor.getName() + " lvl" +actor.getCombatLevel() + " for " + splat.getAmount() + " damage. SPLAT!" + actor.isDead();
////		out = source + " hit " + actor.getName() + " lvl" +actor.getCombatLevel() + " for " + splat.getAmount() + " damage. SPLAT!" + dead;
////		//oh i forgot to add the logger no wunder it wasnt working oops :/
////		blog(out);
////		blog("HP%: " + actor.getHealthRatio() + " | MAX%: " + actor.getHealthScale());
//	}

//	@Subscribe
//	public void onAnimationChanged (AnimationChanged event)
//	{
////		return;
//////		blog("RAW-" + event.toString());
//////		Actor a = event.getActor();
//////		Actor a;
////		WorldPoint w = a.getWorldLocation();
//////		blog("RAW-" + a.getAnimation());
//////		blog("RAW-" + a.getName());
//////		blog("RAW-" + w.getX() + "," + w.getY());
//////		Actor actor = event.getActor();
////		Actor actor = a;
////		int id = -1;
////
////		if (actor instanceof NPC)
////		{
////			id = ((NPC) actor).getId();
////		}
////		else if (actor instanceof Player)
////		{
////			id = ((Player) actor).getId();
////		}
////		blog("RAW-" + id + "-" + w.getX() + "," + w.getY() + "-" + a.getName() + "-" + a.getAnimation());
//	}






	//LETS DO THIS SCAPESHIZZZ

	@Subscribe
	public void onPreMapLoad(PreMapLoad event)
	{
		blog(event.toString());
		blog("MAP: Map changed, don't ask which one :-)");
	}

	@Subscribe
	public void onCanvasSizeChanged(CanvasSizeChanged event)
	{
		if (!config.canvas()) return;
		blog("CANVAS: yo someone said the canvas shifted vibes idk man" +  " <> " + client.getCanvasWidth()  +  "." + client.getCanvasHeight());
		//todo add cooldown if ya  want idk yer vibe call man
	}

	@Subscribe
	public void onFocusChanged(FocusChanged event)
	{
		if (!config.focus()) return;
		String focus = "";
		if (event.isFocused())
		{
			focus = "FOCUS: Welcom bacc :)";
		} else if (!event.isFocused())
		{
			focus = "FOCUS: hey wehre u goin?";
		}
		blog(focus);
		//TODO BROKKMEN PLS FIX
	}

	@Subscribe
	public void onResizeableChanged(ResizeableChanged event)
	{
		String resize = "";
		if (event.isResized())
		{
			resize = "SIZE: BIG MODE ACTIVATED!";
		} else if (!event.isResized())
		{
			resize = "SIZE: tinysmallmodeactivated";
		}
		blog(resize);
	}

	@Subscribe
	public void onWorldChanged(WorldChanged event)
	{
		blog("WORLD: Hopping and bouncing to World #" + client.getWorld());
		//TODO do the umm type here toooo
	}

	@Subscribe
	public void onWorldListLoad(WorldListLoad event)
	{
//		blog("WORLD: Hopping and bouncing to World #" + client.getWorld());
		//TODO maybe
	}

//	@Subscribe
//	public void onItemSpawned(ItemSpawned event)
//	{
//		blog("TITEM: ADD" + resolveTileItem(event.getItem()) + " @ " + resolveTile(event.getTile()));
//		//todo check for scene load too
//	}
//
//	@Subscribe
//	public void onItemQuantityChanged(ItemQuantityChanged event)
//	{
//		blog("TITEM: CHANGE" + resolveTileItem(event.getItem()) + " @ " + resolveTile(event.getTile()) + " " + event.getOldQuantity() + ">" + event.getNewQuantity());
//		//todo check for scene load too not omn this one though prolly idk
//	}
//
//	@Subscribe
//	public void onItemDespawned(ItemDespawned event)
//	{
//		blog("TITEM: DEL" + resolveTileItem(event.getItem()) + " @ " + resolveTile(event.getTile()));
//		//todo check for scene load too not hert either silly gooseer
//	}

	@Subscribe
	public void onMenuOptionClicked(MenuOptionClicked event)
	{
		if (!config.actions()) return;
		blog("ACTION: " + event.getMenuEntry() + /*"-" */ " ||| " + event.getMenuTarget() + " ||| " + client.getMouseCanvasPosition());
		//TODO EXPANDOPTION (big)
	}

	@Subscribe
	public void onStatChanged(StatChanged e)
	{
//		blog("RAW-SKILL: " + e.toString());
//		blog("SKILL : " + "Your lvl " + e.getLevel() + " -" + e.getSkill().name() + "- has leveled up by -" + e.getXp() + "- glorius points.");
	}

	@Subscribe
	public void onOverheadTextChanged(OverheadTextChanged e)
	{
//		blog("RAW-HEAD: " + e.toString());
//		blog("HEAD: " + e.getActor().getName() + "SCREAMS" + e.getOverheadText());
	}

	@Subscribe
	public void onPlayerMenuOptionsChanged(PlayerMenuOptionsChanged e)
	{
//		blog(e.toString());
		MenuEntry[] ent = client.getMenu().getMenuEntries();
//		MenuEntry ent1 = ent[1]
//
//	// 0 oob 0 sheild +0
//		if (ent.length == 0) {return;}
		if (ent.length == 0) {return;} //todo uhh maybe just return after alll i guess idk
//		;
		MenuEntry ent1 = ent[0];

		NPC npc = ent1.getNpc();

		if (npc != null)
		{
			String info =
					"Name: " + npc.getName() + "\n" +
							"ID: " + npc.getId() + "\n" +
							"Index: " + npc.getIndex() + "\n" +
							"Location: " + npc.getWorldLocation();

			tooltipManager.add
				(
//					new Tooltip("Goblin | ID: 123 | Index: 47")
//					new Tooltip(info)
//					tooltipManager.add(new Tooltip("Hello!"))
//					new Tooltip("Hello!")
					new Tooltip(info)
			);
		}
	}

	public  String bugtip = ";";
//	@Subscribe
//	public void onMenuEntryAdded(MenuEntryAdded e)
//	{
////		blog(e.toString());
//
////		blog(e.toString());
//		MenuEntry[] ent = client.getMenu().getMenuEntries();
////		MenuEntry ent1 = ent[1];
//		MenuEntry ent1 = ent[0];
//
////		NPC npc = ent1.getNpc();
//        NPC npc = null;
//        try {
//            npc = ent[2].getNpc();
//        } catch (Exception ex) {
////            throw new RuntimeException(ex);
//			//TODO MMMMMM YUMMMMY EXCEMPTIONS
//        }
//
//        if (npc != null)
//		{
////			String info =
//			bugtip =
////					"Name: " + npc.getName() + "\n" +
////							"ID: " + npc.getId() + "\n" +
////							"Index: " + npc.getIndex() + "\n" +
////							"Location: " + npc.getWorldLocation();
//					"Name: " + npc.getName() + "<br>" +
//							"ID: " + npc.getId() + "<br>" +
//							"Index: " + npc.getIndex() + "<br>" +
//							"Location: " + npc.getWorldLocation();
//
////			tooltipManager.add
////					(
////					new Tooltip("Goblin | ID: 123 | Index: 47")
////					new Tooltip(info)
////					tooltipManager.add(new Tooltip("Hello!"))
////					new Tooltip("Hello!")
////							new Tooltip(info)
////					);
////			bugtip = ent1.toString();
////			bugtip = ent0.toString();
////			bugtip = ent1.toString();
//		}
//		else
//		{
//			bugtip = "";
//			bugtip = "<br>nonpc";
//		}
//
//
//
////		@Subscribe
////		public void onMenuEntryAdded(MenuEntryAdded e)
////		{
////			MenuEntry[] ent = client.getMenu().getMenuEntries();
////
////			bugtip = "Entries: " + ent.length;
////
////			for (int i = 0; i < ent.length; i++)
////			{
////				bugtip += /*"\n"*/ "<br>" + i + ": " + ent[i].toString();
////			}
////		}
//	}
private int tileCounter = 0;
	@Subscribe
	public void onClientTick(ClientTick e)
	{
		if (bugtip != null)
		{
			tooltipManager.add(new Tooltip(bugtip));
//			tooltipManager.add(new Tooltip("A;LSDJ;ASJD;LASJD;LAJSD;JSAKL;DJALKSJD"));
		}
		else
		{
			tooltipManager.add(new Tooltip("A;LSDJ;ASJD;LASJD;LAJSD;JSAKL;DJALKSJD"));
		}

		Player player = client.getLocalPlayer();

		if (player == null)
		{
			return;
		}

		WorldPoint point = WorldPoint.fromLocal(client, player.getLocalLocation());

		if (point != null && !walkedTiles.containsKey(point) && config.doWalkTiles())
		{
			tileCounter++;
			walkedTiles.put(point, tileCounter);
		}
//		WorldPoint point = WorldPoint.fromLocal(client, player.getLocalLocation());
//
//		if (point != null && walkedTiles.add(point))
//		{
//			tileCounter++;
//		}

//		walkedTiles.add(player.getWorldLocation());

//		walkedTiles.add(
//				WorldPoint.fromLocal(client, player.getLocalLocation())
//		);
	}

	@Subscribe
	public void onActorDeath(ActorDeath e)
	{
		if (!config.death()) return;
		//tdod todo also do the other dumb waty cause silly and spam :3 #mukipmoment
//		blog("RAW-DEAD: " + e.toString() + "|" + e.getActor().getName());
		Actor a = e.getActor();
		String out = "RAW-DEAD: " + e.toString() + "_" + a.getName() + "|lvl" + a.getCombatLevel() + " ";

		if (a instanceof NPC)
		{
			NPC n = (NPC) a;
			// NPC-specific code here
			out = out + "NPC-" + n.getId() + "|" + n.getIndex();

		}
		if (a instanceof Player)
		{
			Player p = (Player) a;
			out += resolvePlayer(p);
		}
		blog(out);

	}

	@Subscribe
	public void onHitsplatApplied(HitsplatApplied e)
	{
		//todo check for render somehow?
//		return;
		if (!config.logHitsplatApplied()) return;
		Hitsplat hs = e.getHitsplat();
		blog("RAW-HIT: " + e.toString()  + " > "  + resolveActor(e.getActor()));
		Actor  a = e.getActor();
		blog("COOK-SPLAT: "  + e.getActor().getName() + " (lvl "  + a.getCombatLevel() + ") was hit for " + hs.getAmount() + "|" + hs.getHitsplatType());
		//TODO MEGATODO  WARNING NIGHTMARE EVENT PLEASE WEAR COGNITOPROTECTIVES

	}

	@Subscribe
	public void onAnimationChanged(AnimationChanged e)
	{
		if (!config.animat()) return;
		blog("RAW-ANIM: " + resolveActor(e.getActor()));
		blog("ANIM: "  + e.getActor().getName() + " is "  + e.getActor().getAnimation()  + "-ing.");

	}

	@Subscribe
	public void onFakeXpDrop(FakeXpDrop e)
	{
		blog("FAKE: "+e.toString());
	}

	@Subscribe
	public void onInteractingChanged(InteractingChanged e)
	{
		if (!config.interac_debbicard()) return;
//		blog("INTR: "+ e.toString());
		blog("RAW-INTR: " + resolveActor(e.getSource()) + " > " + resolveActor(e.getTarget()));
		blog("INTR: " + e.getSource().getName() + " > " + e.getTarget().getName());
	}

	@Subscribe
	public void onItemSpawned(ItemSpawned e)
	{
		if (!config.newitempile()) return;
		String actors = "";
		Actor[] actorss = getActorsOnTileGPT(e.getTile());
		for (int i = 0; i < actorss.length ; i++)
		{
		 actors += resolveActor(actorss[i]) + " & ";
		}


		blog("RAW-PILE: -ADD- " + resolveTileItem(e.getItem()) + " @ " + resolveTile(e.getTile()) + " ^ " + actors);
		blog("PILE: " + "New " + resolveTileItem(e.getItem()) + " just dropped @ " + resolveTile(e.getTile()) + " under " + actorss.length + " sets of feets, go get it!");
	}

	@Subscribe
	public void onItemDespawned(ItemDespawned e)
	{
		if (!config.lostitempile()) return;
		String actors = "";
		Actor[] actorss = getActorsOnTileGPT(e.getTile());
		for (int i = 0; i < actorss.length ; i++)
		{
			actors += resolveActor(actorss[i]) + " & ";
//			actors.append(resolveActor(actorss[i])).append(" & ");
// i don get it jrobo
			//i mean maybe i do but thats worse u idjito
		}


		blog("RAW-PILE: -LOSS- " + resolveTileItem(e.getItem()) + " @ " + resolveTile(e.getTile()) + " ^ " + actors);
		blog("PILE: " + "Old " + resolveTileItem(e.getItem()) + " just dropped into the abyss beneath @ " + resolveTile(e.getTile()) + " under " + actorss.length + " sets of feets, so sad :(");
	}

	@Subscribe
	public void onItemQuantityChanged(ItemQuantityChanged e)
	{
		if (!config.sameitempile()) return;
		String actors = "";
		Actor[] actorss = getActorsOnTileGPT(e.getTile());
		for (int i = 0; i < actorss.length ; i++)
		{
			actors += resolveActor(actorss[i]) + " & ";
		}


		blog("RAW-PILE: -AMT- " + resolveTileItem(e.getItem()) + " @ " + resolveTile(e.getTile()) + " ^ " + actors);
		blog("PILE: " + "New quantity of " + resolveTileItem(e.getItem()) + " just dropped @ " + resolveTile(e.getTile()) + " under " + actorss.length + " sets of feets, charming.");
	}

	@Subscribe
		public void onNpcSpawned(NpcSpawned e)
		{
			if (!config.guySPawn()) return;
		 	blog("RAW-SPAWN: " + e.toString() + "   " + resolveActor(e.getActor()));
		 	blog("SPAWN: " + e.getActor().getName() + " is here, say hello.");
		}

		@Subscribe
			public void onNpcDespawned(NpcDespawned e)
			{
				if (!config.guyGoBye()) return;
				blog("RAW-GONE: " + e.toString() + "   " + resolveActor(e.getActor()));
				blog("GONE: " + e.getActor().getName() + " has left, wave goodbye o/.");
			}
			
			@Subscribe
				public void onPlayerSpawned(PlayerSpawned e)
				{
				 	if (!config.friendArrive()) return;
					blog("RAW-PRAWN: " + e.toString() + "   " + resolveActor(e.getActor()));
					blog("PRAWN: " + "Your friend " + e.getActor().getName() + " has arrived, smile and wave :).");
				}

	@Subscribe
	public void onPlayerDespawned(PlayerDespawned e)
	{
		if (!config.friendSayGoodbye()) return;
		blog("RAW-BYE: " + e.toString() + "   " + resolveActor(e.getActor()));
		blog("BYE: " + "Your friend " + e.getActor().getName() + " has left, wave goodbye vigorously o/.");
	}

	@Subscribe
		public void onVarbitChanged(VarbitChanged e)
		{
			if (!config.marbit_the_varbit()) return;
//			blog("VARB: " + e.toString());
			blog("RAW-VARB: $" + e.getIndex() + "|" + e.getLongValue() + "|" + e.getValue() + "|" + e.getVarbitId() + "|" + e.getVarpId() + "$");
		}

		@Subscribe
			public void onVolumeChanged(VolumeChanged e)
			{
			    if (!config.volm()) return;
//				blog("VOLM: " + e.toString());
//				blog("VOLM: " + "[O" + client.getMusicVolume() + "O"  + client.getPreferences().getSoundEffectVolume() + "O" + client.getPreferences().getAreaSoundEffectVolume() + "]");
				blog("RAW-VOLM: " + "[M." + client.getMusicVolume() + "|S."  + client.getPreferences().getSoundEffectVolume() + "|A." + client.getPreferences().getAreaSoundEffectVolume() + "]");
			}

	@Subscribe
		public void onItemContainerChanged(ItemContainerChanged e)
		{

			screamMachine();


			String paddingtonBun = "_______________________________________________________________";
			String DeltaRuneList = "l";
			String prependington = ";";
			String newEvent = "-------------------------------\n";
			itracker.pinvNow = itracker.scanPinv(e.getItemContainer().getItems());
			//INV
            if (e.getContainerId() == InventoryID.INV)
			// big g wrong again hahahhahhaha i win :<--)
			{
//                logArea.replaceRange("", 0, 9999);
				//lol i figured this wopuld bug haha silly :3
				logArea.setText("");
//				jext.setText("");
				// was there the whole time dubble sillysilly :3 #doublekipmoment

                if (!config.ITEMWATCHDANGERCOGITEMHAZARD()) return;
                Item[] items = e.getItemContainer().getItems();
                VerboseItem[] verboseItems = itracker.scanPinv(items);
                String topanel = "";
                for (int i = 0; i < 27; i++)
                {
                    VerboseItem v = verboseItems[i];
//                    topanel += v.name + v.id + v.quant + v.slot + "\n"; //  TDOO TODO STUPID BNROKE ASS LINE WHY YOU NO WORK ANYMORE GRRR ANGRY
//                    topanel += v.name + v.id + v.quant + v.slot;
					topanel += v.name;
					topanel += v.id;
					topanel += v.quant;
					topanel += v.slot;
					topanel += "\n";
                    //todo v.tostring
                }
				//BIG MONEY MONEY
				DeltaRuneList = itracker.catchAndCompare(itracker.pinvLast, itracker.pinvNow);

				if (client.getWidget(WidgetInfo.BANK_CONTAINER) != null
						&& !client.getWidget(WidgetInfo.BANK_CONTAINER).isHidden())
				{
					prependington = "⛓BANK⛓";
				}
				else
				{
					prependington = "ϕPCKTϕ";
				}
				//todo elseelse

//                logArea.append(topanel);
//				logArea.append(paddingtonBun);
//				logArea.append(prependington);
//				logArea.append(DeltaRuneList);

				String out = topanel + paddingtonBun + prependington + DeltaRuneList;
				String out2 = newEvent + DeltaRuneList;
				logArea.append(out);
//				jext.add(out2);
                try {
                    doctarmario.insertString(doctarmario.getLength(), out2, greenBold);
                } catch (BadLocationException ex) {
                    throw new RuntimeException(ex);
                }
                jext.setCaretPosition(jext.getDocument().getLength());
//                itemFeederGrid.setCaretPosition(itemFeederGrid.getDocument().getLength());
				scrollPaneRightSide.getVerticalScrollBar().setValue(
						scrollPaneRightSide.getVerticalScrollBar().getMaximum()
				);

//				itemFeederGrid.add(new JLabel(forTheGlyphins[ftgLastIndex].name()));
//				String name = forTheGlyphins[ftgLastIndex-1].name; // im sorry wait how is this valid and how did it happene? oh wait ythat s not a commernt its just gray and sad oops
//				int id = forTheGlyphins[ftgLastIndex-1].id;
//				name = client.getItemDefinition(id).getName();
//				int qd = forTheGlyphins[ftgLastIndex-1].quant;
//				itemFeederGrid.add(new JLabel("CHANGE: " + name + "." + qd + " <> " + id + " [] " + (ftgLastIndex-1))); //todo AHA off bi 1 index to defaultedized hahah i am proud sm,ile
//				itemFeederGrid.revalidate();
//				itemFeederGrid.repaint();
				String name;
				for (int i = ftgStartIndex; i < ftgLastIndex; i++)
				{
                    int id = forTheGlyphins[i].id;
                    name = client.getItemDefinition(id).getName();
                    int qd = forTheGlyphins[i].quant;
                    itemFeederGrid.add(new JLabel("CHANGE: " + name + "." + qd + " <> " + id + " [] " + (i))); //todo AHA off bi 1 index to defaultedized hahah i am proud sm,ile
                }

                itemFeederGrid.revalidate();
				itemFeederGrid.repaint();

                // dont forgor to checcc for player goose lol

//				itracker.pinvLast = itracker.pinvNow
				itracker.pinvLast = itracker.scanPinv(e.getItemContainer().getItems());

            }
        }


//	private final Set<WorldPoint> walkedTiles = new LinkedHashSet<>();
private final Map<WorldPoint, Integer> walkedTiles = new LinkedHashMap<>();
//	private int tileCounter = 0;
	private TrailOverlay trailOverlay;

//	@Subscribe
//	public void onGameTick(GameTick event)
//	{
//		Player player = client.getLocalPlayer();
//
//		if (player == null)
//		{
//			return;
//		}
//
//		walkedTiles.add(player.getWorldLocation());
//	}









//	@Provides
//	ExampleConfig provideConfig(ConfigManager configManager){return configManager.getConfig(ExampleConfig.class);}




	public class megalogsidepanel extends PluginPanel
	{
		public megalogsidepanel()
		{
			// Build the panel contents here
		}
	}

	megalogsidepanel sidepanel;

	JTextArea logArea = new JTextArea();
	JTextField loginput = new JTextField();
	@Inject
	public ClientToolbar clientToolbar;
	public void setuplogtab() throws IOException
	{

//		/*public*/ megalogsidepanel sidepanel = new megalogsidepanel();
		/*public*/ sidepanel = new megalogsidepanel();

		JPanel box = new JPanel();
		sidepanel.add(box);

		BufferedImage icon = ImageUtil.loadImageResource(
				ExamplePlugin.class, "icon.png"
		);


		NavigationButton navButton = NavigationButton.builder()
				.tooltip("megalog")
				.icon(icon)
				.priority(4)
				.panel(sidepanel)
				.build();



		clientToolbar.addNavigation(navButton);



//		JTextArea logArea = new JTextArea();

//		logArea.setEditable(false);
		logArea.setLineWrap(true);

		logArea.setForeground(Color.WHITE);
		logArea.setBackground(new Color(35, 35, 35));
		logArea.setCaretColor(Color.WHITE);

//		JTextField input = new JTextField();

		loginput.addActionListener(e -> {
			String text = loginput.getText();

//			System.out.println(text);

//			logArea.append(text);
//			blog(text);

			loginput.setText("");
		});

//		JScrollPane scrollPane = new JScrollPane(logArea);

//		sidepanel.add(scrollPane);
		sidepanel.add(loginput);
		sidepanel.add(logArea);


//		/*public*/ megalogsidepanel sidepanel = new megalogsidepanel();
	}

	public  String newsessionmessage = "WELCOME TO WARIO WORLD!";
	public  boolean newsessionlightswitch = true;
	public int eventcount = -10;
	public void blog(String message) {
//		long time = System.currentTimeMillis();

//		if (newsessionlightswitch == true)
//		{
//			String newseshmesh = time + ": " + newsessionmessage + "\n";
//			logArea.append(newseshmesh);
//
//			newsessionlightswitch = false;
//		}
//
//		String out = time + ": " + message + "\n";
//
//		logArea.append(out);

		try {
			String out = System.currentTimeMillis() + " | " + eventcount + " | " + message;

			logWriter.write(out);
			logWriter.newLine();
			logWriter.flush();
		} catch (IOException e) {
			throw new RuntimeException(e);
		}

	}


	private File metaFile = new File(RuneLite.RUNELITE_DIR, "megalog.meta");
	public int newSessionID = -100;
	public void fileinitinizationinator () throws Exception
	{
		// TEMPORARY: CREATE META FILE
//		metaFile.createNewFile();

		try {
// CHECK META FILE
			if (!metaFile.exists())
			{
//			throw new RuntimeException("MEGALOG META FILE MISSING. CALL THE POLICE.");

				JOptionPane.showMessageDialog(
						null,
						"MEGALOG META FILE MISSING. CALL THE POLICE.",
						"FATAL ERROR",
						JOptionPane.ERROR_MESSAGE
				);

				System.exit(1);
			}


			List<String> lines = Files.readAllLines(metaFile.toPath(), StandardCharsets.UTF_8);

//		List<String> lines = Files.readAllLines(metaFile.toPath());

			if (lines.isEmpty())
			{
				throw new RuntimeException("META FILE IS EMPTY. CALL THE POLICE.");
			}

			String lastLine = lines.get(lines.size() - 1);

			String sessionID = lastLine.replaceAll(".*?(\\d{1,5})$", "$1");

			int lastSessionID = Integer.parseInt(sessionID);

			newSessionID = lastSessionID + 1;

			long time = System.currentTimeMillis();

//			String line = System.currentTimeMillis() + " | SESSION CREATED: " + newSessionID + "\n";
			String line = "\n" + System.currentTimeMillis() + " | SESSION CREATED: " + newSessionID;

			Files.write(metaFile.toPath(),
					Collections.singletonList(line),
					StandardCharsets.UTF_8,
					StandardOpenOption.APPEND
			);


//            Files.write(
//                    metaFile.toPath(),
//					String.format("%d | SESSION CREATED: %05d",
//							System.currentTimeMillis(),
//							newSessionID)
//
////                    time + ": " + Collections.singletonList(String.format("SESSION CREATED: %05d", newSessionID)),
////				INVESTIAGTE THIS PURRCENT ----->						  ^
//                    StandardCharsets.UTF_8,
//                    StandardOpenOption.APPEND
//            );
		} catch (HeadlessException e) {
			throw new RuntimeException(e);
		} catch (IOException e) {
			throw new RuntimeException(e);
		} catch (NumberFormatException e) {
			throw new RuntimeException(e);
		}
		catch (Exception e) {
			JOptionPane.showMessageDialog(
					null,
					e,
					"FATAL ERROR",
					JOptionPane.ERROR_MESSAGE);
			throw new Exception(e);
		}
	}

	public void fileshutinator () throws  Exception
	{
// TEMPORARY: CREATE META FILE
//		metaFile.createNewFile();

		try {
// CHECK META FILE
			if (!metaFile.exists())
			{
//			throw new RuntimeException("MEGALOG META FILE MISSING. CALL THE POLICE.");

				JOptionPane.showMessageDialog(
						null,
						"MEGALOG META FILE MISSING. CALL THE POLICE.",
						"FATAL ERROR",
						JOptionPane.ERROR_MESSAGE
				);

				System.exit(1);
			}


			List<String> lines = Files.readAllLines(metaFile.toPath(), StandardCharsets.UTF_8);

//		List<String> lines = Files.readAllLines(metaFile.toPath());

			if (lines.isEmpty())
			{
				throw new RuntimeException("META FILE IS EMPTY. CALL THE POLICE.");
			}

			String lastLine = lines.get(lines.size() - 1);

			String sessionID = lastLine.replaceAll(".*?(\\d{1,5})$", "$1");

			int lastSessionID = Integer.parseInt(sessionID);

			int newSessionID = lastSessionID + 0;

			long time = System.currentTimeMillis();

//			String line = System.currentTimeMillis() + " | SESSION CREATED: " + newSessionID + "\n";
			String line = "\n" + System.currentTimeMillis() + " | SESSION DESTROYED: " + newSessionID;

			Files.write(metaFile.toPath(),
					Collections.singletonList(line),
					StandardCharsets.UTF_8,
					StandardOpenOption.APPEND
			);


//            Files.write(
//                    metaFile.toPath(),
//					String.format("%d | SESSION CREATED: %05d",
//							System.currentTimeMillis(),
//							newSessionID)
//
////                    time + ": " + Collections.singletonList(String.format("SESSION CREATED: %05d", newSessionID)),
////				INVESTIAGTE THIS PURRCENT ----->						  ^
//                    StandardCharsets.UTF_8,
//                    StandardOpenOption.APPEND
//            );
		} catch (HeadlessException e) {
			throw new RuntimeException(e);
		} catch (IOException e) {
			throw new RuntimeException(e);
		} catch (NumberFormatException e) {
			throw new RuntimeException(e);
		}
		catch (Exception e) {
			JOptionPane.showMessageDialog(
					null,
					e,
					"FATAL ERROR",
					JOptionPane.ERROR_MESSAGE);
			throw new Exception(e);
		}
	}

	private File logFile = new File(RuneLite.RUNELITE_DIR, "megalog.log");
	private BufferedWriter logWriter;
	public void initlogging () throws IOException
	{
		logFile.createNewFile();
		logWriter = new BufferedWriter(new FileWriter(logFile, true));

		String out = "\n" + System.currentTimeMillis() + " | " + eventcount + " | " + "Hello MEGALOG " + "o/ --- " + "SESSION " + newSessionID + "\n";

//		logWriter.write("Hello MEGALOG");
		logWriter.write(out);
		logWriter.newLine();
		logWriter.flush();
	}

	public void endlogging () throws IOException {
		String out = "\n" + System.currentTimeMillis() + " | " + eventcount + " | " + "Goodbye MEGALOG " + "\\o --- " + "SESSION " + newSessionID + "\n";
		logWriter.write(out);
		logWriter.newLine();
		logWriter.flush();
	}


//	Item[] currinv;
//	Item[] previnv;
//	Item[] currbank;
//	Item[] prevbank;
//	Item[] delta;

	ItemContainer currinv;
	ItemContainer previnv;
	ItemContainer currbank;
	ItemContainer prevbank;
	//	Item[] deltapositive;
//	Item[] deltanegative;
	List<Item> deltapositive;
	List<Item> deltanegative;
	public void compareinventorymemory()
	{
//		deltapositive = new Item[]{};
//		deltanegative = new Item[]{};
		deltapositive.clear();
		deltanegative.clear();
		//TRICKY CODE DO UPDATE ASP
		if (previnv == null)
		{
			previnv = currinv;
			return;
		}

		Item[] currarray = currinv.getItems();

		for (Item item : currarray)
		{
			if(previnv.contains(item.getId()))
			{
				if(previnv.count(item.getId()) == item.getQuantity())
				{
					// do nothing
					continue;
				}
			}
			else
			{
				if (!previnv.contains(item.getId()))
				{
					deltapositive.add(item);
				}
//				else if (previnv.count(item.getId()) != )
				else
				{

				}
			}
		}



//		for(Item item : currinv)
//		{
//			if (previnv.)
//		}
	}

	public void newcompareinventorymemory()
	{
		// idk man
	}
	ItemContainer previousInventory;
	ItemContainer currentInventory;
	public void deltaGPT()
	{

		if (previousInventory == null)
		{
			previousInventory = currentInventory;
			return;
		}


		blog("how bout here?");
		Set<Integer> itemIds = new HashSet<>();

		for (Item item : previousInventory.getItems())
		{
			if (item.getId() != -1)
				itemIds.add(item.getId());
		}
		blog("maybe here?");

		for (Item item : currentInventory.getItems())
		{
			if (item.getId() != -1)
				itemIds.add(item.getId());
		}
		blog("here?");
		for (int id : itemIds)
		{
			int previous = previousInventory.count(id);
			int current = currentInventory.count(id);

			int delta = current - previous;
			blog(String.valueOf(delta));
			if (delta != 0)
			{
				String name = client.getItemDefinition(id).getName();
				blog(name + ": " + (delta > 0 ? "+" : "") + delta);
			}
		}
	}


	public void congragtulateonspecialnumber(){}

	public void checklogsizeandwarnplayeriftoofat(){}


//		Path directory = Paths.get("megalog");
//		Files.createDirectories(directory);
//
//		Path metaFile = directory.resolve("metadata.txt");
//		Path logFile = directory.resolve("megalog.txt");


//public String resolveTileItem(TileItem titem)
//{
//	String out = "";
//	out = "<|" + titem.getId() + "|" + titem.getQuantity() + "|>";
//	return out;
//	//TODO get owener and mayb otherts sutff and matbe id to name mayb e
//}

public String resolveTile(Tile tile)
{
	String out = "";
	//todo thi s shjizzz complimacated
	//todo thi s shjizzz complimacated
	WorldPoint point = tile.getWorldLocation();
	out = "<" + point.getX() + "." + point.getY() + "." + point.getPlane() + ">";
	return out;
}

public String resolvePlayer(Player p)
{
	return "h";
}


public String resolveActor(Actor a)
{
// return "";
 String loc = "";
 loc = "<" + a.getWorldLocation().getX() + "." + a.getWorldLocation().getY() + "." + a.getWorldLocation().getPlane() + ">";
 String iden = "[" + a.getName() + "|" + "lvl"  +a.getCombatLevel() + "|"  + a.getHealthRatio() + "/" +a.getHealthScale() + "]";
 String idenB = "";
// String dead = "" + a.isDead();
	String dead = "";
 if (a.isDead())
 {
//	 dead = ""SKULLEMOJI
	 dead = "Dead ";
 }
 else
 {
	 dead  = "";
 }


String npc = "";
 if (a  instanceof NPC)
 {
	 NPC n = (NPC) a;
	npc = "N{" + n.getIndex() + "|"  + n.getId() + "}N";
 }

	String plr = "";
	if (a  instanceof Player)
	{
		Player p = (Player) a;
		plr = "P{" + p.getName() + "|" + p.getId() +  "}P";
	}


// return "";
return dead + iden + " @ " + loc + "   " + npc +  plr;
}

public String resolveItem(Item i)
{
	String item = i.toString();
	return item;
}

	public String resolveTileItem(TileItem titem)
	{
		int t = titem.getId();
		int q = titem.getQuantity();
		int o = titem.getOwnership();
		String n = client.getItemDefinition(t).getName();

//		return "Δ" + n + ":" + t + "x" + q + "(" + o +")Δ";
		return "Δ" + n + ":x:" + q +  "-" + t + "-" + "(" + o +")Δ";
	}




//	private Actor[] getActorsOnTile(Tile tile)
	public Actor[] getActorsOnTileGPT(Tile tile)
	{
		List<Actor> actors = new ArrayList<>();

		WorldPoint location = tile.getWorldLocation();
		WorldArea tileArea = new WorldArea(location, 1, 1);

		WorldView worldView = client.findWorldViewFromWorldPoint(location);

		for (Player player : worldView.players())
		{
			if (player.getWorldArea().intersectsWith(tileArea))
			{
				actors.add(player);
			}
		}

		for (NPC npc : worldView.npcs())
		{
			if (npc.getWorldArea().intersectsWith(tileArea))
			{
				actors.add(npc);
			}
		}

		return actors.toArray(new Actor[0]);
	}

	public String resolveForItemStander(){return "";}

	public  JPanel feedpanel = new JPanel();
	public JPanel itemFeederGrid = new JPanel();
//		public  JTextArea jext = new JTextArea();
		public  JTextPane jext = new JTextPane();
		public StyledDocument doctarmario = jext.getStyledDocument();
		public SimpleAttributeSet redBold = new SimpleAttributeSet();
	public SimpleAttributeSet greenBold = new SimpleAttributeSet();

	public JPanel doublepane = new JPanel();
	JScrollPane scrollPaneRightSide = new JScrollPane(itemFeederGrid, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

	public void setupFeedPanel()
	{

		doublepane.setLayout(new BoxLayout(doublepane, BoxLayout.X_AXIS));
		doublepane.add(feedpanel);
//		doublepane.add(itemFeederGrid);

		doctarmario = jext.getStyledDocument();

		StyleConstants.setBold(redBold, true);
		StyleConstants.setForeground(redBold, Color.RED);

		StyleConstants.setBold(greenBold, true);
		StyleConstants.setForeground(greenBold, Color.GREEN);
		StyleConstants.setFontSize(greenBold, 24 );

		JFrame overlayWindow = new JFrame("MEGALOG");

//		JPanel feedpanel = new JPanel();
		feedpanel.add(new JLabel("MEGALOG IS ALIVE"));

		feedpanel.setLayout(new BoxLayout(feedpanel, BoxLayout.Y_AXIS));

//		JTextArea textArea = new JTextArea();
		JScrollPane scrollPane = new JScrollPane(jext, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
//		JScrollPane scrollPaneRightSide = new JScrollPane(itemFeederGrid, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		feedpanel.add(scrollPane);
//		itemFeederGrid.add(scrollPaneRightSide);
		doublepane.add(scrollPaneRightSide);

//		JTextArea jext = new JTextArea();
		jext.setText("hi");
		jext.setBackground(Color.gray);
//		jext.setLineWrap(true);

		feedpanel.setBackground(Color.gray);
		feedpanel.setBackground(Color.darkGray);

//		feedpanel.add(jext);

//		itemFeederGrid.setLayout(new GridLayout(1, 10, 3, 3));
//		itemFeederGrid.setLayout(new GridLayout(30, 1, 3, 3));
		itemFeederGrid.setLayout(new GridLayout(0, 1, 3, 3));

		itemFeederGrid.add(new JLabel("beans here"));
		itemFeederGrid.add(new JLabel("beans here"));
		itemFeederGrid.add(new JLabel("beans here"));
		itemFeederGrid.add(new JLabel("beans here"));
		itemFeederGrid.add(new JLabel("beans here"));
		itemFeederGrid.add(new JLabel("beans here"));
		itemFeederGrid.add(new JLabel("beans here"));
		itemFeederGrid.add(new JLabel("beans here"));
		itemFeederGrid.add(new JLabel("beans here"));
		for (int i = 0; i < 30; i++) {
			itemFeederGrid.add(new JLabel("pingas7"));
		}

		itemFeederGrid.setBackground(Color.black);



//		overlayWindow.add(feedpanel);
//		overlayWindow.add(sidepanel);
		overlayWindow.add(doublepane);
// todo funny flashy bugs lol oh and ask if can have multipanel
		overlayWindow.setSize(300, 400);
		overlayWindow.setLocation(100, 100);
		overlayWindow.setAlwaysOnTop(false);
		overlayWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		overlayWindow.setVisible(true);
	}


	public void screamMachine()
	{
		try
		{
			AudioInputStream audio = AudioSystem.getAudioInputStream(
//					new File("C:/YourPath/donkeykong.wav")
					new File("C:/project foundboard/soundclips/20251215-163946_donkey kong orgasm.wav")
			);

			Clip clip = AudioSystem.getClip();
			clip.open(audio);
			clip.start();
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
	}


}










