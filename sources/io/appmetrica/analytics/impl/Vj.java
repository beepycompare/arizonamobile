package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;
public final class Vj implements InterfaceC0474ob {
    public final UserProfile f818a;

    public Vj(UserProfile userProfile) {
        this.f818a = userProfile;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.reportUserProfile(this.f818a);
    }
}
