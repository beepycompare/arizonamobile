package io.appmetrica.analytics.impl;

import java.util.Map;
public final class C0741yj extends AbstractC0299hh {
    public C0741yj(C0442n5 c0442n5) {
        super(c0442n5);
        c0442n5.a().a();
    }

    @Override
    public final boolean a(C0236f6 c0236f6) {
        Object remove;
        for (Map.Entry entry : c0236f6.p.entrySet()) {
            C0432ml c0432ml = this.f1021a.u;
            String str = (String) entry.getKey();
            byte[] bArr = (byte[]) entry.getValue();
            if (bArr != null) {
                c0432ml.getClass();
                if (bArr.length != 0) {
                    remove = c0432ml.b.put(str, bArr);
                    byte[] bArr2 = (byte[]) remove;
                    C0536ql c0536ql = c0432ml.f1104a;
                    c0536ql.d.insert(c0536ql.f1173a, c0536ql.c.toByteArray((C0510pl) c0536ql.b.fromModel(c0432ml.b)));
                }
            }
            remove = c0432ml.b.remove(str);
            byte[] bArr22 = (byte[]) remove;
            C0536ql c0536ql2 = c0432ml.f1104a;
            c0536ql2.d.insert(c0536ql2.f1173a, c0536ql2.c.toByteArray((C0510pl) c0536ql2.b.fromModel(c0432ml.b)));
        }
        return true;
    }
}
