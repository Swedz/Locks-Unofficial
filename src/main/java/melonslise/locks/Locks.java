package melonslise.locks;

import melonslise.locks.common.event.LocksEvents;
import melonslise.locks.common.init.LocksComponents;
import melonslise.locks.common.init.LocksContainerTypes;
import melonslise.locks.common.init.LocksEnchantments;
import melonslise.locks.common.init.LocksFeatures;
import melonslise.locks.common.init.LocksItems;
import melonslise.locks.common.init.LocksNetwork;
import melonslise.locks.common.init.LocksRecipeSerializers;
import melonslise.locks.common.init.LocksSoundEvents;
import melonslise.locks.common.init.LocksVillagerTrades;
import net.fabricmc.api.ModInitializer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class Locks implements ModInitializer
{
	public static final String ID = "locks";

	public static final Logger LOGGER = LogManager.getLogger();

	@Override
	public void onInitialize() {

		//EnumModifier.run();
		//TODO: run the EnumModifier class to add enchantments to the game

		LocksComponents.register();
		LocksItems.register();
		LocksEnchantments.register();
		LocksSoundEvents.register();
		LocksContainerTypes.register();
		LocksRecipeSerializers.register();
		LocksVillagerTrades.register();
		LocksEvents.register();
		LocksNetwork.register();
		LocksFeatures.register();
		// TODO config
		//NeoForgeConfigRegistry.INSTANCE.register(ID, ModConfig.Type.COMMON, LocksConfig.SPEC);
		//NeoForgeConfigRegistry.INSTANCE.register(ID, ModConfig.Type.SERVER, LocksServerConfig.SPEC);
	}
}
