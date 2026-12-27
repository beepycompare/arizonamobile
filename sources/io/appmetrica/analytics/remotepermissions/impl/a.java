package io.appmetrica.analytics.remotepermissions.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.remotepermissions.internal.config.FeatureConfig;
public final class a implements Converter {
    public final b f1429a = new b();

    public final byte[] a(FeatureConfig featureConfig) {
        return MessageNano.toByteArray(this.f1429a.fromModel(featureConfig));
    }

    @Override
    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.f1429a.fromModel((FeatureConfig) obj));
    }

    @Override
    public final FeatureConfig toModel(byte[] bArr) {
        return this.f1429a.toModel((e) MessageNano.mergeFrom(new e(), bArr));
    }
}
