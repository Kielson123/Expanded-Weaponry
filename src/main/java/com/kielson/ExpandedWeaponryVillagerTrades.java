package com.kielson;

import com.kielson.item.ExpandedWeaponryItems;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.entity.npc.villager.VillagerTrades;
import net.minecraft.world.item.Items;

public class ExpandedWeaponryVillagerTrades {

    public static void initialize() {
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.ARMORER, 3, factories -> {
            boolean replaced = false;
            for (int i = 0; i < factories.size(); i++) {
                if (factories.get(i) instanceof VillagerTrades.ItemsForEmeralds offer && offer.itemStack.is(Items.SHIELD)) {
                    factories.set(i, new VillagerTrades.ItemsForEmeralds(
                            ExpandedWeaponryItems.IRON_SHIELD, 5, 1, 12, 10, 0.2F
                    ));
                    replaced = true;
                }
            }
            if (!replaced) {
                factories.add(new VillagerTrades.ItemsForEmeralds(
                        ExpandedWeaponryItems.IRON_SHIELD, 5, 1, 12, 10, 0.2F
                ));
            }
        });
    }
}
