package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
public final class C0259g3 implements IBinaryDataHelper {
    public final IBinaryDataHelper f998a;

    public C0259g3(IBinaryDataHelper iBinaryDataHelper) {
        this.f998a = iBinaryDataHelper;
    }

    @Override
    public final byte[] get(String str) {
        return this.f998a.get(str);
    }

    @Override
    public final void insert(String str, byte[] bArr) {
        this.f998a.insert(str, bArr);
    }

    @Override
    public final void remove(String str) {
        this.f998a.remove(str);
    }
}
