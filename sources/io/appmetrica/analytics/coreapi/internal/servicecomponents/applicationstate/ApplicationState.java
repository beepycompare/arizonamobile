package io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate;

import io.appmetrica.analytics.impl.M2;
public enum ApplicationState {
    UNKNOWN("unknown"),
    BACKGROUND(M2.g),
    VISIBLE("visible");

    private final String f336a;

    ApplicationState(String str) {
        this.f336a = str;
    }

    public static ApplicationState fromString(String str) {
        ApplicationState[] values;
        ApplicationState applicationState = UNKNOWN;
        for (ApplicationState applicationState2 : values()) {
            if (applicationState2.f336a.equals(str)) {
                return applicationState2;
            }
        }
        return applicationState;
    }

    public String getStringValue() {
        return this.f336a;
    }
}
