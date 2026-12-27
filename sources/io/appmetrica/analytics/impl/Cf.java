package io.appmetrica.analytics.impl;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;
public final class Cf {
    public final String f501a;
    public final JSONObject b;
    public final EnumC0393l8 c;

    public Cf(String str, JSONObject jSONObject, EnumC0393l8 enumC0393l8) {
        this.f501a = str;
        this.b = jSONObject;
        this.c = enumC0393l8;
    }

    public final String toString() {
        return "Candidate{trackingId='" + this.f501a + "', additionalParams=" + this.b + ", source=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
