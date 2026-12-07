package com.example;

import com.google.inject.Provides;
import javax.inject.Inject;
import javax.swing.*;

import lombok.extern.slf4j.Slf4j;
import net.runelite.api.*;
import net.runelite.api.coords.WorldPoint;
import net.runelite.api.events.*;
import net.runelite.client.RuneLite;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ClientShutdown;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.ClientToolbar;
import net.runelite.client.ui.NavigationButton;
import net.runelite.client.ui.PluginPanel;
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
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Slf4j
@PluginDescriptor(
		name = "Example"
)
public class ExamplePlugin extends Plugin
{
	@Inject
	private Client client;

	@Inject
	private ExampleConfig config;

	//https://youtu.be/xbgQ6xR9NbQ?t=5940 oops
	//https://youtu.be/xbgQ6xR9NbQ?t=5940 dammit
	@Inject
	private TooltipManager tooltipManager;

	@Override
	protected void startUp() throws Exception
	{
		log.debug("Example started!");

		fileinitinizationinator();

		initlogging();

		setuplogtab();

		blog("blog here welcome to blog blog o/");

//		previnv = new ItemContainer() {
//		}
	}

	@Override
	protected void shutDown() throws Exception
	{
		log.debug("Example stopped!");

		fileshutinator();
		endlogging();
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
			client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", "Eggxample says " + config.greeting(), null);

			blog("GAMESTATE: LOGIN ed on wolrd " +client.getWorld() );
		}
	}

	@Subscribe
	public void onChatMessage(ChatMessage chatMessage)
	{
		String messagein = chatMessage.toString();
		blog(messagein);
	}

	@Subscribe
	public void
	onItemContainerChanged(ItemContainerChanged event)
	{
//		return;
//		String yap = "ITEM: " + event.toString();
//		blog(yap);
//		ItemContainer container = event.getItemContainer();
////		int id = 93;
//		int id = event.getContainerId();
//		String name = "";
//		for (InventoryID inventory : InventoryID.values())
//		{
//			if (inventory.getId() == id)
//			{
//				name = inventory.name();
////				blog(name);
//				break;
//			}
//		}
//		String bap = "ITEM: " + name;
//		blog(bap);
//
//		if(id == InventoryID.INVENTORY.getId())
//		{
//			blog("invtest");
////			previnv = currinv;
////			currinv = container.getItems();
//			currinv = container;
//
//			previousInventory = previnv;
//			currentInventory = currinv;
//			deltaGPT();
//			previnv = currinv;
//		}
//
//		if(id == InventoryID.BANK.getId())
//		{
////			prevbank = currbank;
//			currbank = container;
//
//			previousInventory = prevbank;
//			currentInventory = currbank;
//			deltaGPT();
//			prevbank = currbank;
//
//		}
//
//		InventoryID inv = InventoryID.values()[event.getContainerId()];
//		String name = InventoryID.name();
//		String name = InventoryID.

//		String bap = event.
	}


	@Subscribe
	public void onHitsplatApplied(HitsplatApplied event)
	{
//return;
//		blog(event.toString());
//		blog(event.getActor().toString() + event.getHitsplat().toString());

//		String out;
//		Actor actor = event.getActor();
//		Hitsplat hitsplat = event.getHitsplat();
//		out = "NAME:" + actor.getName() + " CL:" + actor.getCombatLevel() + " AMT:" + hitsplat.getAmount();
//		blog(out);
//
//		Hitsplat splat = event.getHitsplat();
//		Actor actor = event.getActor();
//		String out;
//		String source = "";
//		String dead = "";
//
//		if (!splat.isMine()){return;}
//		if (splat.isMine()){source = "You";}
//		if (splat.isOthers()){source = source + "Someone";}
//		if (actor.getHealthRatio() == 0){dead += " Oh dear, you killed it...";}
//		if (actor.getHealthRatio() == -1){dead += " Oh dear, you broke it...";}
//
//		out = "You hit " + actor.getName() + " for " + splat.getAmount() + " damage. SPLAT!" + actor.isDead();
//		out = source + " hit " + actor.getName() + " lvl" +actor.getCombatLevel() + " for " + splat.getAmount() + " damage. SPLAT!" + actor.isDead();
//		out = source + " hit " + actor.getName() + " lvl" +actor.getCombatLevel() + " for " + splat.getAmount() + " damage. SPLAT!" + dead;
//		//oh i forgot to add the logger no wunder it wasnt working oops :/
//		blog(out);
//		blog("HP%: " + actor.getHealthRatio() + " | MAX%: " + actor.getHealthScale());
	}

	@Subscribe
	public void onAnimationChanged (AnimationChanged event)
	{
//		return;
////		blog("RAW-" + event.toString());
////		Actor a = event.getActor();
////		Actor a;
//		WorldPoint w = a.getWorldLocation();
////		blog("RAW-" + a.getAnimation());
////		blog("RAW-" + a.getName());
////		blog("RAW-" + w.getX() + "," + w.getY());
////		Actor actor = event.getActor();
//		Actor actor = a;
//		int id = -1;
//
//		if (actor instanceof NPC)
//		{
//			id = ((NPC) actor).getId();
//		}
//		else if (actor instanceof Player)
//		{
//			id = ((Player) actor).getId();
//		}
//		blog("RAW-" + id + "-" + w.getX() + "," + w.getY() + "-" + a.getName() + "-" + a.getAnimation());
	}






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
		blog("CANVAS: yo someone said the canvas shifted vibes idk man");
	}

	@Subscribe
	public void onFocusChanged(FocusChanged event)
	{
		String focus = "";
		if (event.isFocused())
		{
			focus = "FOCUS: Welcom bacc :)";
		} else if (!event.isFocused())
		{
			focus = "FOCUS: hey wehre u goin?";
		}
		blog(focus);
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
//		MenuEntry ent1 = ent[1];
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
	@Subscribe
	public void onMenuEntryAdded(MenuEntryAdded e)
	{
//		blog(e.toString());

//		blog(e.toString());
		MenuEntry[] ent = client.getMenu().getMenuEntries();
//		MenuEntry ent1 = ent[1];
		MenuEntry ent1 = ent[0];

//		NPC npc = ent1.getNpc();
        NPC npc = null;
        try {
            npc = ent[2].getNpc();
        } catch (Exception ex) {
//            throw new RuntimeException(ex);
			//TODO MMMMMM YUMMMMY EXCEMPTIONS
        }

        if (npc != null)
		{
//			String info =
			bugtip =
					"Name: " + npc.getName() + "\n" +
							"ID: " + npc.getId() + "\n" +
							"Index: " + npc.getIndex() + "\n" +
							"Location: " + npc.getWorldLocation();

//			tooltipManager.add
//					(
//					new Tooltip("Goblin | ID: 123 | Index: 47")
//					new Tooltip(info)
//					tooltipManager.add(new Tooltip("Hello!"))
//					new Tooltip("Hello!")
//							new Tooltip(info)
//					);
//			bugtip = ent1.toString();
//			bugtip = ent0.toString();
//			bugtip = ent1.toString();
		}



//		@Subscribe
//		public void onMenuEntryAdded(MenuEntryAdded e)
//		{
//			MenuEntry[] ent = client.getMenu().getMenuEntries();
//
//			bugtip = "Entries: " + ent.length;
//
//			for (int i = 0; i < ent.length; i++)
//			{
//				bugtip += /*"\n"*/ "<br>" + i + ": " + ent[i].toString();
//			}
//		}
	}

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
	}




	@Provides
	ExampleConfig provideConfig(ConfigManager configManager){return configManager.getConfig(ExampleConfig.class);}




	public class megalogsidepanel extends PluginPanel
	{
		public megalogsidepanel()
		{
			// Build the panel contents here
		}
	}



	JTextArea logArea = new JTextArea();
	JTextField loginput = new JTextField();
	@Inject
	public ClientToolbar clientToolbar;
	public void setuplogtab() throws IOException
	{

		/*public*/ megalogsidepanel sidepanel = new megalogsidepanel();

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


public String resolveTileItem(TileItem titem)
{
	String out = "";
	out = "<|" + titem.getId() + "|" + titem.getQuantity() + "|>";
	return out;
	//TODO get owener and mayb otherts sutff and matbe id to name mayb e
}

public String resolveTile(Tile tile)
{
	String out = "";
	//todo thi s shjizzz complimacated
	//todo thi s shjizzz complimacated
	WorldPoint point = tile.getWorldLocation();
	out = "<" + point.getX() + "." + point.getY() + "." + point.getPlane() + ">";
	return out;
}




}










