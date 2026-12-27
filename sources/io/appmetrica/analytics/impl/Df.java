package io.appmetrica.analytics.impl;

import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class Df implements InterfaceC0316i8 {
    public final Qf f520a;
    public final List<Cf> b;

    public Df(Qf qf, List<Cf> list) {
        this.f520a = qf;
        this.b = list;
    }

    @Override
    public final List<Cf> a() {
        return this.b;
    }

    @Override
    public final Object b() {
        return this.f520a;
    }

    public final Qf c() {
        return this.f520a;
    }

    public final String toString() {
        return "PreloadInfoData{chosenPreloadInfo=" + this.f520a + ", candidates=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
