package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.services.FrameworkDetector;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class Dc extends Lambda implements Function0 {
    public final Ec f519a;

    public Dc(Ec ec) {
        super(0);
        this.f519a = ec;
    }

    @Override
    public final Object invoke() {
        Vc c0400lf;
        Ec ec = this.f519a;
        Wc wc = ec.f;
        L9 l9 = ec.b;
        C0273gh c0273gh = ec.f534a;
        F4 f4 = ec.c;
        C0685wf c0685wf = ec.d;
        wc.getClass();
        if (FrameworkDetector.isNative()) {
            C0292ha i = Na.I.i();
            Bundle applicationMetaData = i.d.getApplicationMetaData(i.f1018a);
            if (StringUtils.isNullOrEmpty(applicationMetaData != null ? applicationMetaData.getString("io.appmetrica.analytics.plugin_id") : null)) {
                c0400lf = new C0554re();
                return c0400lf.a();
            }
        }
        c0400lf = new C0400lf(l9, c0273gh, f4, c0685wf);
        return c0400lf.a();
    }
}
