package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;
public final class Qf implements InterfaceC0419m8 {
    public final String f737a;
    public final JSONObject b;
    public final boolean c;
    public final boolean d;
    public final EnumC0393l8 e;

    public Qf(String str, JSONObject jSONObject, boolean z, boolean z2, EnumC0393l8 enumC0393l8) {
        this.f737a = str;
        this.b = jSONObject;
        this.c = z;
        this.d = z2;
        this.e = enumC0393l8;
    }

    @Override
    public final EnumC0393l8 a() {
        return this.e;
    }

    public final JSONObject b() {
        if (this.c) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("trackingId", this.f737a);
                if (this.b.length() > 0) {
                    jSONObject.put("additionalParams", this.b);
                }
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
        return null;
    }

    public final JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("trackingId", this.f737a);
            jSONObject.put("additionalParams", this.b);
            jSONObject.put("wasSet", this.c);
            jSONObject.put("autoTracking", this.d);
            jSONObject.put("source", this.e.f1080a);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public final String toString() {
        return "PreloadInfoState{trackingId='" + this.f737a + "', additionalParameters=" + this.b + ", wasSet=" + this.c + ", autoTrackingEnabled=" + this.d + ", source=" + this.e + AbstractJsonLexerKt.END_OBJ;
    }

    public static Qf a(JSONObject jSONObject) {
        EnumC0393l8 enumC0393l8;
        String optStringOrNull = JsonUtils.optStringOrNull(jSONObject, "trackingId");
        JSONObject optJsonObjectOrDefault = JsonUtils.optJsonObjectOrDefault(jSONObject, "additionalParams", new JSONObject());
        int i = 0;
        boolean optBooleanOrDefault = JsonUtils.optBooleanOrDefault(jSONObject, "wasSet", false);
        boolean optBooleanOrDefault2 = JsonUtils.optBooleanOrDefault(jSONObject, "autoTracking", false);
        String optStringOrNull2 = JsonUtils.optStringOrNull(jSONObject, "source");
        EnumC0393l8.b.getClass();
        EnumC0393l8[] values = EnumC0393l8.values();
        int length = values.length;
        while (true) {
            if (i >= length) {
                enumC0393l8 = null;
                break;
            }
            enumC0393l8 = values[i];
            if (Intrinsics.areEqual(enumC0393l8.f1080a, optStringOrNull2)) {
                break;
            }
            i++;
        }
        if (enumC0393l8 == null) {
            enumC0393l8 = EnumC0393l8.c;
        }
        return new Qf(optStringOrNull, optJsonObjectOrDefault, optBooleanOrDefault, optBooleanOrDefault2, enumC0393l8);
    }
}
