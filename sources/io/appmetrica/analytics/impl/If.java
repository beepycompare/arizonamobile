package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.data.BaseProtobufStateSerializer;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.IOException;
public final class If extends BaseProtobufStateSerializer {
    public final Nf a() {
        return new Nf();
    }

    @Override
    public final MessageNano defaultValue() {
        return new Nf();
    }

    @Override
    public final Nf toState(byte[] bArr) throws IOException {
        return (Nf) MessageNano.mergeFrom(new Nf(), bArr);
    }

    @Override
    public final Object defaultValue() {
        return new Nf();
    }
}
