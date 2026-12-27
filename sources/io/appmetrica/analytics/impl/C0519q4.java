package io.appmetrica.analytics.impl;
public final class C0519q4 {
    public final String f1166a;
    public final Integer b;
    public final String c;

    public C0519q4(String str, Integer num, String str2) {
        this.f1166a = str;
        this.b = num;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0519q4.class == obj.getClass()) {
            C0519q4 c0519q4 = (C0519q4) obj;
            if (!this.f1166a.equals(c0519q4.f1166a)) {
                return false;
            }
            Integer num = this.b;
            if (num == null ? c0519q4.b != null : !num.equals(c0519q4.b)) {
                return false;
            }
            String str = this.c;
            if (str != null) {
                return str.equals(c0519q4.c);
            }
            if (c0519q4.c == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f1166a.hashCode() * 31;
        Integer num = this.b;
        int hashCode2 = (hashCode + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.c;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }
}
