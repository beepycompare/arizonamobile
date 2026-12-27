package com.arizona.game;

import ru.mrlargha.commonui.core.UIElementID;
class GameTestBackendHarnessController {
    void armIfEnabled() {
    }

    void onFrontendMessageDelivered(UIElementID uiElementID) {
    }

    boolean onLiveFrontendMessage(int frontendId, UIElementID uiElementID, int subId, String message, boolean allowDebugLoginStart, boolean recordTrace) {
        return false;
    }

    void onVisibilityApplied(UIElementID uiElementID, boolean visibility) {
    }

    boolean shouldSuppressVisibilityChange(UIElementID uiElementID, boolean visibility) {
        return false;
    }

    void stop() {
    }

    GameTestBackendHarnessController() {
    }

    static GameTestBackendHarnessController create(GTASA gtasa) {
        return new GameTestBackendHarnessController();
    }

    void destroy() {
        stop();
    }
}
