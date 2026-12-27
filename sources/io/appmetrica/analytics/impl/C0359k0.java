package io.appmetrica.analytics.impl;
public final class C0359k0 {
    public final String f1066a;
    public final long b;

    public C0359k0(String str, long j) {
        this.f1066a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0359k0.class == obj.getClass()) {
            C0359k0 c0359k0 = (C0359k0) obj;
            if (this.b != c0359k0.b) {
                return false;
            }
            String str = this.f1066a;
            if (str == null ? c0359k0.f1066a == null : str.equals(c0359k0.f1066a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f1066a;
        int hashCode = str != null ? str.hashCode() : 0;
        long j = this.b;
        return (hashCode * 31) + ((int) (j ^ (j >>> 32)));
    }
}
