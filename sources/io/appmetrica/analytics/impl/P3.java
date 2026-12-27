package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.data.BaseProtobufStateSerializer;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
public final class P3 extends BaseProtobufStateSerializer {
    public final O3 a() {
        return new O3();
    }

    @Override
    public final MessageNano defaultValue() {
        return new O3();
    }

    @Override
    public final O3 toState(byte[] bArr) {
        return (O3) MessageNano.mergeFrom(new O3(), bArr);
    }

    @Override
    public final Object defaultValue() {
        return new O3();
    }
}
