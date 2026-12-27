package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
public final class Ig {
    public final SafePackageManager f603a;

    public Ig(SafePackageManager safePackageManager) {
        this.f603a = safePackageManager;
    }

    public final T9 a(Context context) {
        Hg ee;
        Na na = Na.I;
        IHandlerExecutor g = na.d.g();
        Zo zo = na.D().c;
        String installerPackageName = this.f603a.getInstallerPackageName(context, context.getPackageName());
        if (installerPackageName != null) {
            int hashCode = installerPackageName.hashCode();
            if (hashCode != -1637701853) {
                if (hashCode != -1046965711) {
                    if (hashCode == -356280397 && installerPackageName.equals("ru.vk.store")) {
                        ee = new C0378kj(context);
                    }
                } else if (installerPackageName.equals("com.android.vending")) {
                    ee = new Qa(context, g);
                }
            } else if (installerPackageName.equals("com.huawei.appmarket")) {
                ee = new C0138bb(context);
            }
            return new T9(new C0534qj(new C0699x3(ee, new fp(zo))), g);
        }
        ee = new Ee(installerPackageName);
        return new T9(new C0534qj(new C0699x3(ee, new fp(zo))), g);
    }

    public Ig() {
        this(new SafePackageManager());
    }
}
