package com.example;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

//@ConfigGroup("example")
//public interface ExampleConfig extends Config
//{
//	@ConfigItem(
//		keyName = "greeting",
//		name = "Welcome Greeting",
//		description = "The message to show to the user when they login"
//	)
//	default String greeting()
//	{
//		return "Hello";
//	}
//}

@ConfigGroup("megalog")
public interface ExampleConfig extends Config
{
	@ConfigItem(
			keyName = "logHitsplatApplied",
			name = "Log hitsplats",
			description = "Enable hitsplat debug output"
	)
	default boolean logHitsplatApplied()
	{
		return false;
	}

	@ConfigItem(
			keyName = "ssssssssssssssssssssssssssssssssssssssssssssssssssssssssss",
//			name = "Log hitsplatsssssssssssssssssssssssssssssssss",
			name = "actions",
			description = "output?"
	)
	default boolean actions()
	{
		return false;
	}

	@ConfigItem(
			keyName = "-1",
			name = "1----------------------------------------------------------------------------------",
			description = "1?"
	)
	default boolean sep1()
	{
		return false;
	}

	@ConfigItem(
			keyName = "overheads",
			name = "overheads",
			description = "output?"
	)
	default boolean overheads()
	{
		return false;
	}

	@ConfigItem(
			keyName = "death",
			name = "death",
			description = "output?"
	)
	default boolean death()
	{
		return false;
	}

	@ConfigItem(
			keyName = "focus",
			name = "focus",
			description = "output?"
	)
	default boolean focus()
	{
		return false;
	}


	@ConfigItem(
			keyName = "canvas",
			name = "canvas",
			description = "output?"
	)
	default boolean canvas()
	{
		return false;
	}

	@ConfigItem(
			keyName = "animat",
			name = "animat",
			description = "output?"
	)
	default boolean animat()
	{
		return false;
	}
}