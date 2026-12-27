package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.LinkedHashMap;
public final class dp {
    public final Context f958a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final Zo c;
    public final Zo d;

    public dp(Context context) {
        this.f958a = context;
        C0732ya c0732ya = new C0732ya(context, "appmetrica_vital.dat", Na.k().w().e(), 0L, 8, null);
        this.c = new Zo(Na.k().y(), c0732ya);
        this.d = new Zo(new C0763zf(Na.k().B().e(context)), c0732ya);
    }

    public final Zo a() {
        return this.c;
    }

    public final Zo b() {
        return this.d;
    }
}
