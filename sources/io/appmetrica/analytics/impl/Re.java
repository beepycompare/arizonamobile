package io.appmetrica.analytics.impl;

import android.content.Context;
import java.io.File;
public final class Re implements InterfaceC0108a7 {
    public final File f753a;
    public final Zg b;

    public Re(File file, Zg zg) {
        this.f753a = file;
        this.b = zg;
    }

    @Override
    public final File a(Context context, String str) {
        return new File(this.f753a, this.b.a(str));
    }
}
