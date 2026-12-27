package io.appmetrica.analytics.impl;

import org.json.JSONObject;
public final class C0421ma {
    public final String f1098a;
    public final int b;
    public final boolean c;

    public C0421ma(JSONObject jSONObject) {
        this.f1098a = jSONObject.getString("name");
        this.c = jSONObject.getBoolean("required");
        this.b = jSONObject.optInt("version", -1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0421ma.class == obj.getClass()) {
            C0421ma c0421ma = (C0421ma) obj;
            if (this.b != c0421ma.b || this.c != c0421ma.c) {
                return false;
            }
            String str = this.f1098a;
            if (str != null) {
                return str.equals(c0421ma.f1098a);
            }
            if (c0421ma.f1098a == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f1098a;
        return ((((str != null ? str.hashCode() : 0) * 31) + this.b) * 31) + (this.c ? 1 : 0);
    }

    public C0421ma(String str, int i, boolean z) {
        this.f1098a = str;
        this.b = i;
        this.c = z;
    }
}
