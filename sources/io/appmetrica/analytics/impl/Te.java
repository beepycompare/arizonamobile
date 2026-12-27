package io.appmetrica.analytics.impl;

import androidx.media3.datasource.cache.CacheDataSink;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Map;
public final class Te implements Converter {
    public final Ya f784a;

    public Te() {
        this(new Ya((int) CacheDataSink.DEFAULT_BUFFER_SIZE, 100, 1000));
    }

    @Override
    public final Xi fromModel(Map<String, String> map) {
        C0513po a2 = this.f784a.a(map);
        E8 e8 = new E8();
        e8.b = ((E4) a2.b).b;
        Map map2 = (Map) a2.f1160a;
        if (map2 != null) {
            e8.f531a = new D8[map2.size()];
            int i = 0;
            for (Map.Entry entry : map2.entrySet()) {
                e8.f531a[i] = new D8();
                e8.f531a[i].f516a = StringUtils.getUTF8Bytes((String) entry.getKey());
                e8.f531a[i].b = StringUtils.getUTF8Bytes((String) entry.getValue());
                i++;
            }
        }
        InterfaceC0543r3 interfaceC0543r3 = a2.b;
        int i2 = ((E4) interfaceC0543r3).f1165a;
        return new Xi(e8, interfaceC0543r3);
    }

    @Override
    public final Object toModel(Object obj) {
        Xi xi = (Xi) obj;
        throw new UnsupportedOperationException();
    }

    public Te(Ya ya) {
        this.f784a = ya;
    }

    public final Map<String, String> a(Xi xi) {
        throw new UnsupportedOperationException();
    }
}
