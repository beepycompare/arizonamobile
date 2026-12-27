package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;
public final class W0 implements Runnable {
    public final UserProfile f823a;
    public final C0645v1 b;

    public W0(C0645v1 c0645v1, UserProfile userProfile) {
        this.b = c0645v1;
        this.f823a = userProfile;
    }

    @Override
    public final void run() {
        C0645v1.a(this.b).reportUserProfile(this.f823a);
    }
}
