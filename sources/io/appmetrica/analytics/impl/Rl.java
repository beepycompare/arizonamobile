package io.appmetrica.analytics.impl;

import android.telephony.TelephonyManager;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
public final class Rl implements FunctionWithThrowable {
    public final Sl f758a;

    public Rl(Sl sl) {
        this.f758a = sl;
    }

    @Override
    public final Object apply(Object obj) {
        TelephonyManager telephonyManager = (TelephonyManager) obj;
        Sl sl = this.f758a;
        if (sl.b.hasPermission(sl.f773a, "android.permission.READ_PHONE_STATE")) {
            return Boolean.valueOf(telephonyManager.isNetworkRoaming());
        }
        return null;
    }
}
