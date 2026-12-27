package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
public final class C0394l9 {
    public final C0342j9 f1084a;
    public final C0368k9 b;
    public final IBinaryDataHelper c;

    public C0394l9(Context context, C0261g5 c0261g5) {
        this(new C0368k9(), new C0342j9(), Na.k().B().a(context, c0261g5));
    }

    public C0394l9(C0368k9 c0368k9, C0342j9 c0342j9, IBinaryDataHelper iBinaryDataHelper) {
        this.b = c0368k9;
        this.f1084a = c0342j9;
        this.c = iBinaryDataHelper;
    }
}
