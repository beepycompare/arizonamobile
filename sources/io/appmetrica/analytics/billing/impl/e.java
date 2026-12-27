package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.coreutils.internal.data.BaseProtobufStateSerializer;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
public final class e extends BaseProtobufStateSerializer {
    public final d a() {
        return new d();
    }

    @Override
    public final MessageNano defaultValue() {
        return new d();
    }

    @Override
    public final d toState(byte[] bArr) {
        return (d) MessageNano.mergeFrom(new d(), bArr);
    }

    @Override
    public final Object defaultValue() {
        return new d();
    }
}
