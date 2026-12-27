package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
public final class Hn {
    public final B0 f587a;
    public final lp b;
    public final C0462o c;
    public final Bl d;
    public final U5 e;
    public final C0758za f;

    public Hn(B0 b0, lp lpVar, C0462o c0462o, Bl bl, U5 u5, C0758za c0758za) {
        this.f587a = b0;
        this.b = lpVar;
        this.c = c0462o;
        this.d = bl;
        this.e = u5;
        this.f = c0758za;
    }

    public static Intent a(Activity activity) {
        return (Intent) SystemServiceUtils.accessSystemServiceSafely(activity, "getting intent", "activity", new FunctionWithThrowable() {
            @Override
            public final Object apply(Object obj) {
                return Hn.b((Activity) obj);
            }
        });
    }

    public static final Intent b(Activity activity) {
        return activity.getIntent();
    }

    public Hn(B0 b0, lp lpVar) {
        this(b0, lpVar, C0570s4.l().a(), C0570s4.l().o(), C0570s4.l().h(), C0570s4.l().k());
    }
}
