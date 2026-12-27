package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
public final class C0349jg implements Converter {
    public final Ua f1057a;

    public C0349jg() {
        this(new Ua(20, 100));
    }

    @Override
    public final Xi fromModel(List<String> list) {
        C0513po a2 = this.f1057a.a((List<Object>) list);
        List list2 = (List) a2.f1160a;
        H8[] h8Arr = new H8[0];
        if (list2 != null) {
            h8Arr = new H8[list2.size()];
            for (int i = 0; i < list2.size(); i++) {
                H8 h8 = new H8();
                h8Arr[i] = h8;
                h8.f582a = StringUtils.getUTF8Bytes((String) list2.get(i));
            }
        }
        a2.b.getBytesTruncated();
        return new Xi(h8Arr, a2.b);
    }

    @Override
    public final Object toModel(Object obj) {
        Xi xi = (Xi) obj;
        throw new UnsupportedOperationException();
    }

    public C0349jg(Ua ua) {
        this.f1057a = ua;
    }

    public final List<String> a(Xi xi) {
        throw new UnsupportedOperationException();
    }
}
