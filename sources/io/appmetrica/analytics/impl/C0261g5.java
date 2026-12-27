package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
public class C0261g5 {
    public final String f1000a;
    public final String b;

    public C0261g5(String str, String str2) {
        this.f1000a = str;
        this.b = str2;
    }

    public final String a() {
        return ApiKeyUtils.createPartialApiKey(this.b);
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.f1000a;
    }

    public boolean d() {
        return false;
    }

    public String e() {
        return this.f1000a + "_" + ApiKeyUtils.createPartialApiKey(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C0261g5 c0261g5 = (C0261g5) obj;
            String str = this.f1000a;
            if (str == null ? c0261g5.f1000a != null : !str.equals(c0261g5.f1000a)) {
                return false;
            }
            String str2 = this.b;
            if (str2 != null) {
                return str2.equals(c0261g5.b);
            }
            if (c0261g5.b == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f1000a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return this.f1000a + "_" + this.b;
    }
}
