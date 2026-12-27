package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.Ho;
public class UserProfileUpdate<T extends Ho> {
    private final Ho f1428a;

    UserProfileUpdate(Ho ho) {
        this.f1428a = ho;
    }

    public T getUserProfileUpdatePatcher() {
        return (T) this.f1428a;
    }
}
