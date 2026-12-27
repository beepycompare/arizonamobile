package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
public final class Gm {
    public final ProtobufStateStorage f573a;
    public final Zo b;

    public Gm(ProtobufStateStorage protobufStateStorage, Zo zo) {
        this.f573a = protobufStateStorage;
        this.b = zo;
    }

    public Gm(Context context) {
        this(((AbstractC0615tn) C0563rn.a(Lm.class)).create(context), Na.k().D().a());
    }
}
