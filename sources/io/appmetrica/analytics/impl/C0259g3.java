package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
public final class C0259g3 implements IBinaryDataHelper {
    public final IBinaryDataHelper f995a;

    public C0259g3(IBinaryDataHelper iBinaryDataHelper) {
        this.f995a = iBinaryDataHelper;
    }

    @Override
    public final byte[] get(String str) {
        return this.f995a.get(str);
    }

    @Override
    public final void insert(String str, byte[] bArr) {
        this.f995a.insert(str, bArr);
    }

    @Override
    public final void remove(String str) {
        this.f995a.remove(str);
    }
}
