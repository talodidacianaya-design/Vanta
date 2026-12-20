
package fr.vanta;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.Identifier;

public class VantaWaypointScreen extends Screen {

    private EditBox nameField;

    public VantaWaypointScreen() {
        super(Component.literal("VANTA WAYPOINTS"));
    }

    @Override
    protected void init() {
        super.init();

        nameField = new EditBox(
                this.font,
                this.width / 2 - 100,
                40,
                200,
                20,
                Component.literal("Nom du waypoint")
        );

        nameField.setHint(Component.literal("Nom du waypoint"));
        this.addRenderableWidget(nameField);
        this.setInitialFocus(nameField);

        this.addRenderableWidget(
                Button.builder(
                                Component.literal("Enregistrer ma position"),
                                button -> {

                                    Minecraft mc = Minecraft.getInstance();

                                    if (mc.player == null || mc.level == null) {
                                        return;
                                    }

                                    String name = nameField.getValue().trim();

                                    if (name.isEmpty()) {
                                        name = "Waypoint "
                                                + (VantaWaypointManager.WAYPOINTS.size() + 1);
                                    }

                                    VantaWaypoint waypoint = new VantaWaypoint(
                                            name,
                                            mc.level.dimension().toString(),
                                            mc.player.getX(),
                                            mc.player.getY(),
                                            mc.player.getZ()
                                    );

                                    VantaWaypointManager.addWaypoint(waypoint);

                                    int index =
                                            VantaWaypointManager.WAYPOINTS.size() - 1;

                                    mc.setScreenAndShow(
                                            new VantaIconSelectorScreen(this, index)
                                    );
                                }
                        )
                        .bounds(this.width / 2 - 100, 70, 200, 20)
                        .build()
        );

        // Boutons de suppression
        for (int i = 0; i < VantaWaypointManager.WAYPOINTS.size(); i++) {

            final int index = i;
            int y = 110 + i * 22;

            this.addRenderableWidget(
                    Button.builder(
                                    Component.literal("SUPPRIMER"),
                                    button -> {
                                        VantaWaypointManager.removeWaypoint(index);

                                        Minecraft.getInstance().setScreenAndShow(
                                                new VantaWaypointScreen()
                                        );
                                    }
                            )
                            .bounds(this.width / 2 + 105, y, 85, 20)
                            .build()
            );
        }
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        super.extractRenderState(graphics);

        int y = 110;

        for (VantaWaypoint waypoint : VantaWaypointManager.WAYPOINTS) {

            if (waypoint.icon != null && !waypoint.icon.isEmpty()) {
                try {
                    Identifier identifier = Identifier.parse(waypoint.icon);
                    Item item = BuiltInRegistries.ITEM.getValue(identifier);

                    if (item != null) {
                        graphics.item(
                                new ItemStack(item),
                                this.width / 2 - 150,
                                y
                        );
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            graphics.text(
                    this.font,
                    waypoint.name
                            + " - X: " + (int) waypoint.x
                            + " Y: " + (int) waypoint.y
                            + " Z: " + (int) waypoint.z,
                    this.width / 2 - 125,
                    y + 4,
                    0xFFFFFFFF
            );

            y += 22;
        }
    }
}
