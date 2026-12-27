package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.data.BaseProtobufStateSerializer;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.IOException;
public final class C0387l2 extends BaseProtobufStateSerializer {
    public final C0361k2 a() {
        return new C0361k2();
    }

    @Override
    public final MessageNano defaultValue() {
        return new C0361k2();
    }

    @Override
    public final C0361k2 toState(byte[] bArr) throws IOException {
        return (C0361k2) MessageNano.mergeFrom(new C0361k2(), bArr);
    }

    @Override
    public final Object defaultValue() {
        return new C0361k2();
    }
}
