package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;
public final class RunnableC0300hi implements Runnable {
    public final UserProfile f1022a;
    public final Ai b;

    public RunnableC0300hi(Ai ai, UserProfile userProfile) {
        this.b = ai;
        this.f1022a = userProfile;
    }

    @Override
    public final void run() {
        Ai ai = this.b;
        Ai.a(ai.f465a, ai.d, ai.e).reportUserProfile(this.f1022a);
    }
}
