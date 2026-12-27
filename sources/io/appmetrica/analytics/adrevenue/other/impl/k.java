package io.appmetrica.analytics.adrevenue.other.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.jvm.internal.DefaultConstructorMarker;
public final class k implements Converter {
    public final b f249a;

    public k() {
        this(null, 1, null);
    }

    public final byte[] a(j jVar) {
        return MessageNano.toByteArray(this.f249a.fromModel(jVar));
    }

    @Override
    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.f249a.fromModel((j) obj));
    }

    public k(b bVar) {
        this.f249a = bVar;
    }

    @Override
    public final j toModel(byte[] bArr) {
        c cVar;
        try {
            cVar = (c) MessageNano.mergeFrom(new c(), bArr);
        } catch (Throwable unused) {
            cVar = new c();
        }
        this.f249a.getClass();
        return new j(cVar.f243a, cVar.b);
    }

    public k(b bVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new b() : bVar);
    }
}
