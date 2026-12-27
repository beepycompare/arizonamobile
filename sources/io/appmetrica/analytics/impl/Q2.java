package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences;
public abstract class Q2 implements ModulePreferences {
    public final Zl f731a;

    public Q2(Zl zl) {
        this.f731a = zl;
    }

    public abstract String a(String str);

    @Override
    public final void flushAsync() {
        this.f731a.flushAsync();
    }

    @Override
    public final boolean getBoolean(String str, boolean z) {
        return ((Yd) this.f731a).a(str, z);
    }

    @Override
    public final int getInt(String str, int i) {
        return ((Yd) this.f731a).a(str, i);
    }

    @Override
    public final long getLong(String str, long j) {
        return ((Yd) this.f731a).a(a(str), j);
    }

    @Override
    public final String getString(String str, String str2) {
        return ((Yd) this.f731a).a(a(str), str2);
    }

    @Override
    public final void putBoolean(String str, boolean z) {
        Yd yd = (Yd) this.f731a;
        yd.d(yd.g(a(str)), z);
    }

    @Override
    public final void putInt(String str, int i) {
        Yd yd = (Yd) this.f731a;
        yd.d(yd.g(str), i);
    }

    @Override
    public final void putLong(String str, long j) {
        Yd yd = (Yd) this.f731a;
        yd.d(yd.g(a(str)), j);
    }

    @Override
    public final void putString(String str, String str2) {
        Yd yd = (Yd) this.f731a;
        yd.d(yd.g(a(str)), str2);
    }
}
