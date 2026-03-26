package melonslise.locks;

import melonslise.locks.client.init.LocksItemModelsProperties;
import melonslise.locks.client.init.LocksNetworkClient;
import melonslise.locks.client.init.LocksScreens;
import net.fabricmc.api.ClientModInitializer;

public class LocksClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        LocksScreens.register();
        LocksItemModelsProperties.register();
        LocksNetworkClient.register();
        // TODO config
        //NeoForgeConfigRegistry.INSTANCE.register(Locks.ID, ModConfig.Type.CLIENT, LocksClientConfig.SPEC);
    }
}
