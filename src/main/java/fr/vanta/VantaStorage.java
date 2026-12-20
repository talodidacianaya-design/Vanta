
package fr.vanta;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class VantaStorage {

    private static final Path CONFIG_DIR =
            FabricLoader.getInstance()
                    .getConfigDir()
                    .resolve("vanta");

    public static void saveSettings() {
        try {
            Files.createDirectories(CONFIG_DIR);

            JsonObject data = new JsonObject();
            data.addProperty("hudColorIndex", VantaConfig.currentColorIndex);

            Files.writeString(
                    CONFIG_DIR.resolve("settings.json"),
                    data.toString()
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadSettings() {
        Path file = CONFIG_DIR.resolve("settings.json");

        if (!Files.exists(file)) return;

        try {
            JsonObject data = JsonParser.parseString(
                    Files.readString(file)
            ).getAsJsonObject();

            int index = data.get("hudColorIndex").getAsInt();

            if (index >= 0 && index < VantaConfig.HUD_COLORS.length) {
                VantaConfig.currentColorIndex = index;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveWaypoints(String worldKey) {
        try {
            Path folder = CONFIG_DIR.resolve("worlds");
            Files.createDirectories(folder);

            JsonArray array = new JsonArray();

            for (VantaWaypoint waypoint : VantaWaypointManager.WAYPOINTS) {
                JsonObject item = new JsonObject();

                item.addProperty("name", waypoint.name);
                item.addProperty("dimension", waypoint.dimension);
                item.addProperty("x", waypoint.x);
                item.addProperty("y", waypoint.y);
                item.addProperty("z", waypoint.z);
                item.addProperty("icon", waypoint.icon == null ? "" : waypoint.icon);

                array.add(item);
            }

            Files.writeString(
                    folder.resolve(worldKey + ".json"),
                    array.toString()
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadWaypoints(String worldKey) {
        Path file = CONFIG_DIR.resolve("worlds").resolve(worldKey + ".json");

        VantaWaypointManager.WAYPOINTS.clear();

        if (!Files.exists(file)) return;

        try {
            JsonArray array = JsonParser.parseString(
                    Files.readString(file)
            ).getAsJsonArray();

            for (int i = 0; i < array.size(); i++) {
                JsonObject item = array.get(i).getAsJsonObject();

                String icon = item.has("icon")
                        ? item.get("icon").getAsString()
                        : "";

                VantaWaypoint waypoint = new VantaWaypoint(
                        item.get("name").getAsString(),
                        item.get("dimension").getAsString(),
                        item.get("x").getAsDouble(),
                        item.get("y").getAsDouble(),
                        item.get("z").getAsDouble(),
                        icon
                );

                VantaWaypointManager.addWaypoint(waypoint);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveStreamerSettings() {
        try {
            Files.createDirectories(CONFIG_DIR);

            JsonObject data = new JsonObject();

            data.addProperty("enabled", VantaStreamerConfig.enabled);
            data.addProperty("hideCoordinates", VantaStreamerConfig.hideCoordinates);
            data.addProperty("hideServerAddress", VantaStreamerConfig.hideServerAddress);
            data.addProperty("hidePlayerNames", VantaStreamerConfig.hidePlayerNames);
            data.addProperty("hideWaypointNames", VantaStreamerConfig.hideWaypointNames);

            Files.writeString(
                    CONFIG_DIR.resolve("streamer.json"),
                    data.toString()
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadStreamerSettings() {
        Path file = CONFIG_DIR.resolve("streamer.json");

        if (!Files.exists(file)) return;

        try {
            JsonObject data = JsonParser.parseString(
                    Files.readString(file)
            ).getAsJsonObject();

            VantaStreamerConfig.enabled =
                    data.has("enabled") && data.get("enabled").getAsBoolean();

            VantaStreamerConfig.hideCoordinates =
                    !data.has("hideCoordinates") || data.get("hideCoordinates").getAsBoolean();

            VantaStreamerConfig.hideServerAddress =
                    !data.has("hideServerAddress") || data.get("hideServerAddress").getAsBoolean();

            VantaStreamerConfig.hidePlayerNames =
                    !data.has("hidePlayerNames") || data.get("hidePlayerNames").getAsBoolean();

            VantaStreamerConfig.hideWaypointNames =
                    !data.has("hideWaypointNames") || data.get("hideWaypointNames").getAsBoolean();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SAUVEGARDE DU THÈME
    public static void saveThemeSettings() {
        try {
            Files.createDirectories(CONFIG_DIR);

            JsonObject data = new JsonObject();
            data.addProperty("darkMode", VantaThemeConfig.darkMode);

            Files.writeString(
                    CONFIG_DIR.resolve("theme.json"),
                    data.toString()
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // CHARGEMENT DU THÈME
    public static void loadThemeSettings() {
        Path file = CONFIG_DIR.resolve("theme.json");

        if (!Files.exists(file)) return;

        try {
            JsonObject data = JsonParser.parseString(
                    Files.readString(file)
            ).getAsJsonObject();

            if (data.has("darkMode")) {
                VantaThemeConfig.darkMode =
                        data.get("darkMode").getAsBoolean();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SAUVEGARDE DU CROSSHAIR
    public static void saveCrosshairSettings() {
        try {
            Files.createDirectories(CONFIG_DIR);

            JsonObject data = new JsonObject();

            data.addProperty(
                    "selectedCrosshair",
                    VantaCrosshairConfig.selectedCrosshair
            );

            Files.writeString(
                    CONFIG_DIR.resolve("crosshair.json"),
                    data.toString()
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // CHARGEMENT DU CROSSHAIR
    public static void loadCrosshairSettings() {
        Path file = CONFIG_DIR.resolve("crosshair.json");

        if (!Files.exists(file)) return;

        try {
            JsonObject data = JsonParser.parseString(
                    Files.readString(file)
            ).getAsJsonObject();

            if (data.has("selectedCrosshair")) {
                int selected = data.get("selectedCrosshair").getAsInt();

                if (selected >= 0 &&
                        selected < VantaCrosshairConfig.CROSSHAIR_NAMES.length) {

                    VantaCrosshairConfig.selectedCrosshair = selected;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
