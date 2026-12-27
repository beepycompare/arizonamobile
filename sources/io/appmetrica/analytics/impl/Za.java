package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.HostRetryInfoProvider;
public final class Za implements HostRetryInfoProvider {
    public final C0763zf f873a;
    public final EnumC0632ue b;

    public Za(C0763zf c0763zf, EnumC0632ue enumC0632ue) {
        this.f873a = c0763zf;
        this.b = enumC0632ue;
    }

    public final EnumC0632ue a() {
        return this.b;
    }

    @Override
    public final long getLastAttemptTimeSeconds() {
        return this.f873a.a(this.b, 0L);
    }

    @Override
    public final int getNextSendAttemptNumber() {
        return this.f873a.a(this.b, 1);
    }

    @Override
    public final void saveLastAttemptTimeSeconds(long j) {
        this.f873a.b(this.b, j);
    }

    @Override
    public final void saveNextSendAttemptNumber(int i) {
        this.f873a.b(this.b, i);
    }
}
