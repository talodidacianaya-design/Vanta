package fr.vanta;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

import java.util.ArrayDeque;
import java.util.Deque;

public class VantaCPSTracker {

    private static final Deque<Long> leftClicks = new ArrayDeque<>();
    private static final Deque<Long> rightClicks = new ArrayDeque<>();

    private static boolean wasLeftPressed = false;
    private static boolean wasRightPressed = false;

    public static void initialize() {

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            if (client.player == null) {
                wasLeftPressed = false;
                wasRightPressed = false;
                return;
            }

            boolean leftPressed = client.options.keyAttack.isDown();
            boolean rightPressed = client.options.keyUse.isDown();

            long now = System.currentTimeMillis();

            if (leftPressed && !wasLeftPressed) {
                leftClicks.addLast(now);
            }

            if (rightPressed && !wasRightPressed) {
                rightClicks.addLast(now);
            }

            wasLeftPressed = leftPressed;
            wasRightPressed = rightPressed;

            cleanClicks(leftClicks, now);
            cleanClicks(rightClicks, now);

            VantaCPSRenderer.leftCPS = leftClicks.size();
            VantaCPSRenderer.rightCPS = rightClicks.size();
        });
    }

    private static void cleanClicks(Deque<Long> clicks, long now) {

        while (!clicks.isEmpty() && now - clicks.peekFirst() >= 1000) {
            clicks.removeFirst();
        }
    }
}