package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class C0661vh extends AbstractC0299hh {
    public final Xe b;
    public final ProtobufStateStorage c;
    public final L2 d;
    public final C0491p2 e;
    public final E2 f;

    public C0661vh(C0442n5 c0442n5, Xe xe) {
        this(c0442n5, xe, ((AbstractC0615tn) C0563rn.a(C0258g2.class)).create(c0442n5.getContext()), new L2(c0442n5.getContext()), new C0491p2(), new E2(c0442n5.getContext()));
    }

    @Override
    public final boolean a(C0236f6 c0236f6) {
        C0442n5 c0442n5 = this.f1021a;
        c0442n5.b.toString();
        if (c0442n5.t.c() && c0442n5.x()) {
            C0258g2 c0258g2 = (C0258g2) this.c.read();
            List list = c0258g2.f994a;
            K2 k2 = c0258g2.b;
            L2 l2 = this.d;
            l2.getClass();
            C0258g2 c0258g22 = null;
            K2 a2 = AndroidUtils.isApiAchieved(28) ? H2.a(l2.f642a, l2.b) : null;
            List list2 = c0258g2.c;
            List list3 = (List) SystemServiceUtils.accessSystemServiceSafelyOrDefault(this.f.f524a, "getting available providers", "location manager", Collections.emptyList(), new D2());
            Xe xe = this.b;
            Context context = this.f1021a.f1113a;
            xe.getClass();
            ArrayList a3 = new C0482oj(context, new SafePackageManager()).a();
            if (CollectionUtils.areCollectionsEqual(a3, list)) {
                a3 = null;
            }
            if (a3 != null || !Oo.a(k2, a2) || !CollectionUtils.areCollectionsEqual(list2, list3)) {
                if (a3 != null) {
                    list = a3;
                }
                c0258g22 = new C0258g2(list, a2, list3);
            }
            if (c0258g22 == null) {
                if (c0442n5.A()) {
                    E9 e9 = c0442n5.n;
                    C0236f6 a4 = C0236f6.a(c0236f6, c0258g2.f994a, c0258g2.b, this.e, c0258g2.c);
                    e9.a(a4, C0665vl.a(e9.c.b(a4), a4.i));
                    long currentTimeSeconds = e9.i.currentTimeSeconds();
                    e9.k = currentTimeSeconds;
                    e9.f529a.a(currentTimeSeconds);
                    return false;
                }
                return false;
            }
            E9 e92 = c0442n5.n;
            C0236f6 a5 = C0236f6.a(c0236f6, c0258g22.f994a, c0258g22.b, this.e, c0258g22.c);
            e92.a(a5, C0665vl.a(e92.c.b(a5), a5.i));
            long currentTimeSeconds2 = e92.i.currentTimeSeconds();
            e92.k = currentTimeSeconds2;
            e92.f529a.a(currentTimeSeconds2);
            this.c.save(c0258g22);
            return false;
        }
        return false;
    }

    public C0661vh(C0442n5 c0442n5, Xe xe, ProtobufStateStorage protobufStateStorage, L2 l2, C0491p2 c0491p2, E2 e2) {
        super(c0442n5);
        this.b = xe;
        this.c = protobufStateStorage;
        this.d = l2;
        this.e = c0491p2;
        this.f = e2;
    }
}
