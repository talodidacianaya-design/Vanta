
package fr.vanta;

import java.util.ArrayList;
import java.util.List;

public class VantaWaypointManager {

    public static final List<VantaWaypoint> WAYPOINTS = new ArrayList<>();

    // Affichage des waypoints
    public static boolean showWaypointsInWorld = true;

    // Distance maximale d'affichage
    public static double maxRenderDistance = 10000.0;

    // Ajouter un waypoint
    public static void addWaypoint(VantaWaypoint waypoint) {

        WAYPOINTS.add(waypoint);

        saveCurrentWorld();
    }

    // Supprimer un waypoint
    public static void removeWaypoint(int index) {

        if (index >= 0 && index < WAYPOINTS.size()) {

            WAYPOINTS.remove(index);

            saveCurrentWorld();
        }
    }

    // Renommer un waypoint
    public static void renameWaypoint(int index, String newName) {

        if (index >= 0
                && index < WAYPOINTS.size()
                && newName != null
                && !newName.isBlank()) {

            WAYPOINTS.get(index).rename(newName);

            saveCurrentWorld();
        }
    }

    // Sauvegarder les waypoints du monde actuel
    public static void saveCurrentWorld() {

        String worldKey = VantaWorldStorage.getWorldKey();

        if (worldKey != null) {
            VantaStorage.saveWaypoints(worldKey);
        }
    }
}
