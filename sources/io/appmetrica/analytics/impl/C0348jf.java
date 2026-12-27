package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.nio.charset.Charset;
import java.util.Map;
import kotlin.text.Charsets;
public final class C0348jf implements Converter {
    @Override
    public final C0339j6[] fromModel(Map<String, String> map) {
        int size = map.size();
        C0339j6[] c0339j6Arr = new C0339j6[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            c0339j6Arr[i2] = new C0339j6();
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            C0339j6 c0339j6 = c0339j6Arr[i];
            Charset charset = Charsets.UTF_8;
            c0339j6.f1054a = entry.getKey().getBytes(charset);
            c0339j6Arr[i].b = entry.getValue().getBytes(charset);
            i++;
        }
        return c0339j6Arr;
    }

    @Override
    public final Object toModel(Object obj) {
        C0339j6[] c0339j6Arr = (C0339j6[]) obj;
        throw new UnsupportedOperationException();
    }

    public final Map<String, String> a(C0339j6[] c0339j6Arr) {
        throw new UnsupportedOperationException();
    }
}
