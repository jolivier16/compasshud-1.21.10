package not.twodandy.compasshud;

import net.fabricmc.api.ModInitializer;

import not.twodandy.compasshud.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Compasshud implements ModInitializer {
	public static final String MOD_ID = "compasshud";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModItems.registerModItems();
	}
}