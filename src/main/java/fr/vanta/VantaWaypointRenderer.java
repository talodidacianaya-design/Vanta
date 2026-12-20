
package fr.vanta;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class VantaWaypointRenderer {

    public static void initialize() {

        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath("vanta", "waypoints"),
                graphics -> {

                    Minecraft mc = Minecraft.getInstance();

                    if (!VantaWaypointManager.showWaypointsInWorld
                            || mc.player == null
                            || mc.level == null) {
                        return;
                    }

                    int screenWidth = graphics.guiWidth();
                    int centerX = screenWidth / 2;

                    for (VantaWaypoint waypoint : VantaWaypointManager.WAYPOINTS) {

                        if (!waypoint.dimension.equals(
                                mc.level.dimension().toString())) {
                            continue;
                        }

                        double dx = waypoint.x - mc.player.getX();
                        double dz = waypoint.z - mc.player.getZ();

                        double distance = Math.sqrt(dx * dx + dz * dz);

                        if (distance > VantaWaypointManager.maxRenderDistance) {
                            continue;
                        }

                        double targetYaw =
                                Math.toDegrees(Math.atan2(dz, dx)) - 90.0;

                        double angle = targetYaw - mc.player.getYRot();

                        while (angle > 180) angle -= 360;
                        while (angle < -180) angle += 360;

                        if (Math.abs(angle) > 45) {
                            continue;
                        }

                        int x = centerX + (int) (angle * screenWidth / 90.0);
                        int y = 60;

                        String text = waypoint.name
                                + " [" + (int) distance + " blocs]";

                        graphics.text(
                                mc.font,
                                text,
                                x,
                                y,
                                0xFF55FFFF,
                                true
                        );
                    }
                }
        );
    }
}
