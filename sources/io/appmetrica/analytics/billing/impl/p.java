package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.billing.internal.config.RemoteBillingConfig;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.jvm.internal.DefaultConstructorMarker;
public final class p implements Converter {
    public final r f273a;

    public p() {
        this(null, 1, null);
    }

    public final byte[] a(RemoteBillingConfig remoteBillingConfig) {
        return MessageNano.toByteArray(this.f273a.fromModel(remoteBillingConfig));
    }

    @Override
    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.f273a.fromModel((RemoteBillingConfig) obj));
    }

    public p(r rVar) {
        this.f273a = rVar;
    }

    @Override
    public final RemoteBillingConfig toModel(byte[] bArr) {
        t tVar;
        try {
            tVar = (t) MessageNano.mergeFrom(new t(), bArr);
        } catch (Throwable unused) {
            tVar = new t();
        }
        return this.f273a.toModel(tVar);
    }

    public p(r rVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new r(null, 1, null) : rVar);
    }
}
