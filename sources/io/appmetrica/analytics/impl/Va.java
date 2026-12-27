package io.appmetrica.analytics.impl;
public final class Va extends P2 {
    public Va(int i) {
        super(i);
    }

    @Override
    public final C0513po a(String str) {
        int i = 0;
        if (str != null) {
            int length = str.length();
            int i2 = this.f718a;
            if (length > i2) {
                String substring = str.substring(0, i2);
                i = str.getBytes().length - substring.getBytes().length;
                str = substring;
            }
        }
        return new C0513po(str, new C0518q3(i));
    }
}
