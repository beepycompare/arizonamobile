package io.appmetrica.analytics.impl;

import android.app.Activity;
import java.util.WeakHashMap;
public final class C0514q {
    public final WeakHashMap f1158a = new WeakHashMap();

    public final boolean a(Activity activity, EnumC0488p enumC0488p) {
        if (activity == null || this.f1158a.get(activity) != enumC0488p) {
            if (activity != null) {
                this.f1158a.put(activity, enumC0488p);
                return true;
            }
            return true;
        }
        return false;
    }
}
