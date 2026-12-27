package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.data.BaseProtobufStateSerializer;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.IOException;
public final class C0368k9 extends BaseProtobufStateSerializer {
    public final O9 a() {
        return new O9();
    }

    @Override
    public final MessageNano defaultValue() {
        return new O9();
    }

    @Override
    public final O9 toState(byte[] bArr) throws IOException {
        return (O9) MessageNano.mergeFrom(new O9(), bArr);
    }

    @Override
    public final Object defaultValue() {
        return new O9();
    }
}
