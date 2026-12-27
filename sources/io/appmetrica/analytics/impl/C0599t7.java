package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.jvm.internal.DefaultConstructorMarker;
public final class C0599t7 implements Converter {
    public final C0573s7 f1218a;

    public C0599t7() {
        this(null, 1, null);
    }

    public final byte[] a(C0625u7 c0625u7) {
        return MessageNano.toByteArray(this.f1218a.fromModel(c0625u7));
    }

    @Override
    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.f1218a.fromModel((C0625u7) obj));
    }

    public C0599t7(C0573s7 c0573s7) {
        this.f1218a = c0573s7;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.C0625u7 toModel(byte[] r2) {
        /*
            r1 = this;
            if (r2 == 0) goto Lf
            io.appmetrica.analytics.impl.D7 r0 = new io.appmetrica.analytics.impl.D7     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            r0.<init>()     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            io.appmetrica.analytics.protobuf.nano.MessageNano r2 = io.appmetrica.analytics.protobuf.nano.MessageNano.mergeFrom(r0, r2)     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            io.appmetrica.analytics.impl.D7 r2 = (io.appmetrica.analytics.impl.D7) r2     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            if (r2 != 0) goto L1a
        Lf:
            io.appmetrica.analytics.impl.D7 r2 = new io.appmetrica.analytics.impl.D7     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            r2.<init>()     // Catch: io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException -> L15
            goto L1a
        L15:
            io.appmetrica.analytics.impl.D7 r2 = new io.appmetrica.analytics.impl.D7
            r2.<init>()
        L1a:
            io.appmetrica.analytics.impl.s7 r1 = r1.f1218a
            io.appmetrica.analytics.impl.u7 r1 = r1.toModel(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0599t7.toModel(byte[]):io.appmetrica.analytics.impl.u7");
    }

    public C0599t7(C0573s7 c0573s7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C0573s7(null, null, 3, null) : c0573s7);
    }
}
