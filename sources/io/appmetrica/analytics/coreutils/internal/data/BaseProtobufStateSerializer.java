package io.appmetrica.analytics.coreutils.internal.data;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateSerializer;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
public abstract class BaseProtobufStateSerializer<T extends MessageNano> implements ProtobufStateSerializer<T> {
    @Override
    public abstract T defaultValue();

    @Override
    public byte[] toByteArray(Object obj) {
        return toByteArray((BaseProtobufStateSerializer<T>) ((MessageNano) obj));
    }

    public byte[] toByteArray(T t) {
        return MessageNano.toByteArray(t);
    }
}
