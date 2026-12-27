package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
public final class C0480oh extends AbstractC0299hh {
    public final C0265g9 b;

    public C0480oh(C0442n5 c0442n5) {
        this(c0442n5, c0442n5.j());
    }

    @Override
    public final boolean a(C0236f6 c0236f6) {
        Aa aa;
        Aa aa2;
        if (!StringUtils.isNullOrEmpty(c0236f6.getName())) {
            C0265g9 c0265g9 = this.b;
            String name = c0236f6.getName();
            if (c0265g9.c == null) {
                c0265g9.a();
            }
            int hashCode = name.hashCode();
            if (c0265g9.c.b.contains(Integer.valueOf(hashCode))) {
                aa2 = Aa.NON_FIRST_OCCURENCE;
            } else {
                C0317i9 c0317i9 = c0265g9.c;
                if (c0317i9.f1037a) {
                    aa = Aa.FIRST_OCCURRENCE;
                } else {
                    aa = Aa.UNKNOWN;
                }
                if (c0317i9.d < 1000) {
                    c0317i9.b.add(Integer.valueOf(hashCode));
                    c0317i9.d++;
                } else {
                    c0317i9.f1037a = false;
                }
                C0394l9 c0394l9 = c0265g9.b;
                C0317i9 c0317i92 = c0265g9.c;
                IBinaryDataHelper iBinaryDataHelper = c0394l9.c;
                C0368k9 c0368k9 = c0394l9.b;
                c0394l9.f1084a.getClass();
                iBinaryDataHelper.insert("event_hashes", c0368k9.toByteArray((C0368k9) C0342j9.a(c0317i92)));
                aa2 = aa;
            }
            c0236f6.k = aa2;
        }
        return false;
    }

    public C0480oh(C0442n5 c0442n5, C0265g9 c0265g9) {
        super(c0442n5);
        this.b = c0265g9;
    }
}
