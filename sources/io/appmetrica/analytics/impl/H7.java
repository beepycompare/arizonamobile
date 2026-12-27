package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.jvm.internal.DefaultConstructorMarker;
public final class H7 implements Converter {
    public final G7 f581a;

    public H7() {
        this(null, 1, null);
    }

    public final byte[] a(I7 i7) {
        return MessageNano.toByteArray(this.f581a.fromModel(i7));
    }

    @Override
    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.f581a.fromModel((I7) obj));
    }

    public H7(G7 g7) {
        this.f581a = g7;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.I7 toModel(byte[] r2) {
        /*
            r1 = this;
            if (r2 == 0) goto Lf
            io.appmetrica.analytics.impl.F7 r0 = new io.appmetrica.analytics.impl.F7     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            r0.<init>()     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            io.appmetrica.analytics.protobuf.nano.MessageNano r2 = io.appmetrica.analytics.protobuf.nano.MessageNano.mergeFrom(r0, r2)     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            io.appmetrica.analytics.impl.F7 r2 = (io.appmetrica.analytics.impl.F7) r2     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            if (r2 != 0) goto L1a
        Lf:
            io.appmetrica.analytics.impl.F7 r2 = new io.appmetrica.analytics.impl.F7     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            r2.<init>()     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            goto L1a
        L15:
            io.appmetrica.analytics.impl.F7 r2 = new io.appmetrica.analytics.impl.F7
            r2.<init>()
        L1a:
            io.appmetrica.analytics.impl.G7 r1 = r1.f581a
            io.appmetrica.analytics.impl.I7 r1 = r1.toModel(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.H7.toModel(byte[]):io.appmetrica.analytics.impl.I7");
    }

    public H7(G7 g7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new G7(null, 1, null) : g7);
    }
}
