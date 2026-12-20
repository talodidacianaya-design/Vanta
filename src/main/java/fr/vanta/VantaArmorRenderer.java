
package fr.vanta;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public class VantaArmorRenderer {

    public static void initialize() {

        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath("vanta", "armor_hud"),
                graphics -> {

                    Minecraft mc = Minecraft.getInstance();

                    if (!VantaArmorConfig.enabled
                            || mc.player == null
                            || mc.gui.hud.isHidden()) {
                        return;
                    }

                    int x = graphics.guiWidth() / 2 + 95;
                    int y = graphics.guiHeight() - 55;

                    EquipmentSlot[] slots = {
                            EquipmentSlot.FEET,
                            EquipmentSlot.LEGS,
                            EquipmentSlot.CHEST,
                            EquipmentSlot.HEAD
                    };

                    for (int i = 0; i < slots.length; i++) {

                        ItemStack armor = mc.player.getItemBySlot(slots[i]);

                        if (!armor.isEmpty()) {
                            graphics.item(
                                    armor,
                                    x,
                                    y - (i * 20)
                            );
                        }
                    }
                }
        );
    }
}
