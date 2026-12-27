package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.ResultReceiver;
public final class Ti extends Q4 {
    public Ti(N4 n4) {
        super(n4);
    }

    @Override
    public final boolean a(C0236f6 c0236f6, L4 l4) {
        Bundle bundle = c0236f6.m;
        this.f729a.a(bundle != null ? (ResultReceiver) bundle.getParcelable("io.appmetrica.analytics.impl.referrer.common.ReferrerResultReceiver") : null);
        return false;
    }
}
