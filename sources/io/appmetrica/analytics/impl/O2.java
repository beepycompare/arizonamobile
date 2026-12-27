package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.text.Charsets;
public class O2 implements ExternalAttribution {
    public final V9 f702a;

    public O2(V9 v9) {
        this.f702a = v9;
    }

    @Override
    public final byte[] toBytes() {
        return MessageNano.toByteArray(this.f702a);
    }

    public final String toString() {
        return "ExternalAttribution(type=`" + AbstractC0240fa.a(this.f702a.f814a) + "`value=`" + new String(this.f702a.b, Charsets.UTF_8) + "`)";
    }
}
