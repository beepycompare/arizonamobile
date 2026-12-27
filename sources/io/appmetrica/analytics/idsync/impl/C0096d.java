package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.idsync.internal.model.IdSyncConfig;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
public final class C0096d implements Converter {
    public final C0097e f425a;

    public C0096d(C0097e c0097e) {
        this.f425a = c0097e;
    }

    public final byte[] a(IdSyncConfig idSyncConfig) {
        return MessageNano.toByteArray(this.f425a.fromModel(idSyncConfig));
    }

    @Override
    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.f425a.fromModel((IdSyncConfig) obj));
    }

    @Override
    public final IdSyncConfig toModel(byte[] bArr) {
        return this.f425a.toModel((m) MessageNano.mergeFrom(new m(), bArr));
    }
}
