/*String group = "megalog";

		for (String key : configManager.getConfigurationKeys(group + "."))
		{
		String keyName = key.substring(group.length() + 1);
		String value = configManager.getConfiguration(group, keyName);

		if ("false".equals(value))
		{
		blog("AAAAAAAA: " + keyName + " IS DISABLED");
		}
		}*/
//todo ^
//todo and uhh is therte i down arrow idc nmdnf

/*SwingUtilities.invokeLater(() ->
		JOptionPane.showMessageDialog(
		null,
		"AAAAAAAA SOME CONFIG OPTIONS ARE DISABLED",
		"MEGALOG WARNING",
		JOptionPane.WARNING_MESSAGE
		)
		);*/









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

	@ConfigItem(
			keyName = "interac_debbicard",
			name = "interac_debbicard",
			description = "output?"
	)
	default boolean interac_debbicard()
	{
		return false;
	}

	@ConfigItem(
			keyName = "newitempile",
			name = "newitempile",
			description = "output?"
	)
	default boolean newitempile()
	{
		return false;
	}

	@ConfigItem(
			keyName = "sameitempile",
			name = "sameitempile",
			description = "output?"
	)
	default boolean sameitempile()
	{
		return false;
	}

	@ConfigItem(
			keyName = "lostitempileSadFace",
			name = "lostitempileSadFace",
			description = "output?"
	)
	default boolean lostitempile()
	{
		return false;
	}

	@ConfigItem(
				keyName = "guySPawnSadFace",
				name = "guySPawnSadFace",
				description = "output?"
		)
		default boolean guySPawn()
		{
			return false;
		}

		@ConfigItem(
					keyName = "guyGoByeSadFace",
					name = "guyGoByeSadFace",
					description = "output?"
			)
			default boolean guyGoBye()
			{
				return false;
			}

				@ConfigItem(
							keyName = "friendArriveSadFace",
							name = "friendArriveSadFace",
							description = "output?"
					)
					default boolean friendArrive()
					{
						return false;
					}

						@ConfigItem(
									keyName = "friendSayGoodbyeSadFace",
									name = "friendSayGoodbyeSadFace",
									description = "output?"
							)
							default boolean friendSayGoodbye()
							{
								return false;
							}
							
							@ConfigItem(
										keyName = "marbit_the_varbit",
										name = "marbit_the_varbit",
										description = "output?"
								)
								default boolean marbit_the_varbit()
								{
									return false;
								}
								
								@ConfigItem(
											keyName = "volm",
											name = "volm",
											description = "output?"
									)
									default boolean volm()
									{
										return false;
									}

									@ConfigItem(
												keyName = "ITEMWATCHDANGERCOGITEMHAZARD",
												name = "ITEMWATCHDANGERCOGITEMHAZARD",
												description = "output?"
										)
										default boolean ITEMWATCHDANGERCOGITEMHAZARD()
										{
											return false;
										}
										
										@ConfigItem(
													keyName = "doWalkTiles",
													name = "doWalkTiles",
													description = "output?"
											)
											default boolean doWalkTiles()
											{
												return false;
											}

											@ConfigItem(
														keyName = "doGreenTiles",
														name = "doGreenTiles",
														description = "output?"
												)
												default boolean doGreenTiles()
												{
													return false;
												}

												@ConfigItem(
															keyName = "doExistTiles",
															name = "doExistTiles",
															description = "output?"
													)
													default boolean doExistTiles()
													{
														return false;
													}
}