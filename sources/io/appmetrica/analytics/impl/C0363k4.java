package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.HashMap;
public final class C0363k4 {
    public final C0176cn f1066a;
    public final W b;

    public C0363k4(C0176cn c0176cn, W w) {
        this.f1066a = c0176cn;
        this.b = w;
    }

    public final C0337j4 a(HashMap hashMap) {
        Hm e = this.f1066a.e();
        AdvertisingIdsHolder identifiers = this.b.getIdentifiers();
        return new C0337j4(C0337j4.a(e.d), C0337j4.a(e.f586a), C0337j4.a(e.b), C0337j4.a(e.j), C0337j4.a(e.i), C0337j4.a(Ib.a(AbstractC0305hn.a(e.k))), C0337j4.a(Ib.a(hashMap)), new IdentifiersResult(identifiers.getGoogle().mAdTrackingInfo == null ? null : identifiers.getGoogle().mAdTrackingInfo.advId, identifiers.getGoogle().mStatus, identifiers.getGoogle().mErrorExplanation), new IdentifiersResult(identifiers.getHuawei().mAdTrackingInfo == null ? null : identifiers.getHuawei().mAdTrackingInfo.advId, identifiers.getHuawei().mStatus, identifiers.getHuawei().mErrorExplanation), new IdentifiersResult(identifiers.getYandex().mAdTrackingInfo != null ? identifiers.getYandex().mAdTrackingInfo.advId : null, identifiers.getYandex().mStatus, identifiers.getYandex().mErrorExplanation), C0337j4.a(Ib.a(e.h)), AbstractC0409lo.a(), e.o + e.z.f973a, C0337j4.a(e.n.f), new Bundle());
    }
}
