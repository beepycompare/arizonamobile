package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.data.BaseProtobufStateSerializer;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
public final class C0510pl extends BaseProtobufStateSerializer {
    public final C0458nl a() {
        return new C0458nl();
    }

    @Override
    public final MessageNano defaultValue() {
        return new C0458nl();
    }

    @Override
    public final C0458nl toState(byte[] bArr) {
        return (C0458nl) MessageNano.mergeFrom(new C0458nl(), bArr);
    }

    @Override
    public final Object defaultValue() {
        return new C0458nl();
    }
}
