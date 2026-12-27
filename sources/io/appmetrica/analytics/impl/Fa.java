package io.appmetrica.analytics.impl;

import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.text.Charsets;
public final class Fa implements InterfaceC0318ia {
    public final C0188d9 f547a = new C0188d9();

    public final C0679w9[] a(byte[] bArr) {
        int i = 0;
        if (bArr != null) {
            Map<String, byte[]> model = this.f547a.toModel(bArr);
            C0679w9[] c0679w9Arr = new C0679w9[model.size()];
            for (Object obj : model.entrySet()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Map.Entry entry = (Map.Entry) obj;
                C0679w9 c0679w9 = new C0679w9();
                c0679w9.f1266a = ((String) entry.getKey()).getBytes(Charsets.UTF_8);
                c0679w9.b = (byte[]) entry.getValue();
                c0679w9Arr[i] = c0679w9;
                i = i2;
            }
            return c0679w9Arr;
        }
        return new C0679w9[0];
    }
}
