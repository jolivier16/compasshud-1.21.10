package not.twodandy.compasshud.item;

import com.nimbusds.oauth2.sdk.id.Identifier;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import not.twodandy.compasshud.Compasshud;

public class ModItems {


    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(compasshud.MOD_ID, name), item);
    }

    public static void registerModItems() {
        Compasshud.LOGGER.info("Registering Mod Items for " + Compasshud.MOD_ID);
    }
}
