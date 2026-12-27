package com.arizona.game.core;
final class TouchpadQueuePolicy {
    static boolean shouldReplaceLast(boolean z, boolean z2) {
        return !z && z2;
    }

    private TouchpadQueuePolicy() {
    }
}
