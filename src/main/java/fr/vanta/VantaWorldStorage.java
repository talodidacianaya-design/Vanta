
package fr.vanta;

import net.minecraft.client.Minecraft;
import net.minecraft.world.level.storage.LevelResource;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class VantaWorldStorage {

    public static String getWorldKey() {

        Minecraft mc = Minecraft.getInstance();

        String worldIdentity;

        // Monde solo : utiliser le chemin réel de la sauvegarde
        if (mc.hasSingleplayerServer()
                && mc.getSingleplayerServer() != null) {

            worldIdentity = "singleplayer:"
                    + mc.getSingleplayerServer()
                    .getWorldPath(LevelResource.ROOT)
                    .toAbsolutePath()
                    .normalize()
                    .toString();

        }
        // Serveur multijoueur
        else if (mc.getCurrentServer() != null) {

            worldIdentity = "multiplayer:"
                    + mc.getCurrentServer().ip;

        }
        else {
            return null;
        }

        return createSafeKey(worldIdentity);
    }

    // Créer un identifiant sécurisé
    private static String createSafeKey(String identity) {

        try {

            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    identity.getBytes(StandardCharsets.UTF_8)
            );

            StringBuilder result = new StringBuilder();

            for (byte b : hash) {
                result.append(String.format("%02x", b));
            }

            return result.toString();

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}
