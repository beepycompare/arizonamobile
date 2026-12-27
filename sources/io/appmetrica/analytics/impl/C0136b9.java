package io.appmetrica.analytics.impl;
public final class C0136b9 {
    public final C0217ed f909a;
    public final C0217ed b;

    public C0136b9() {
        this(new C0471o8(), new C0266ga(), new C0126b());
    }

    public C0136b9(C0471o8 c0471o8, C0266ga c0266ga, C0126b c0126b) {
        C0217ed c0217ed = new C0217ed(c0471o8);
        this.f909a = c0217ed;
        c0217ed.a(EnumC0162c9.NONE, c0471o8);
        c0217ed.a(EnumC0162c9.EXTERNALLY_ENCRYPTED_EVENT_CRYPTER, c0266ga);
        c0217ed.a(EnumC0162c9.AES_VALUE_ENCRYPTION, c0126b);
        this.b = new C0217ed(c0471o8);
    }
}
