package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.text.Charsets;
public class O2 implements ExternalAttribution {
    public final V9 f699a;

    public O2(V9 v9) {
        this.f699a = v9;
    }

    @Override
    public final byte[] toBytes() {
        return MessageNano.toByteArray(this.f699a);
    }

    public final String toString() {
        return "ExternalAttribution(type=`" + AbstractC0240fa.a(this.f699a.f811a) + "`value=`" + new String(this.f699a.b, Charsets.UTF_8) + "`)";
    }
}
