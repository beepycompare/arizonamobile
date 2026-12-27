package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
public final class Pn {
    public final Rn f726a;
    public final Rn b;

    public Pn(Context context) {
        if (new SafePackageManager().hasSystemFeature(context, "android.hardware.telephony")) {
            this.f726a = new Y2(new Sl(context));
            this.b = new Y2(new C0424md(context));
            return;
        }
        this.f726a = new C0548r8();
        this.b = new C0548r8();
    }
}
