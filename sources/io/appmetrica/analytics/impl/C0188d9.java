package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;
public final class C0188d9 implements Converter {
    @Override
    public final byte[] fromModel(Map<String, byte[]> map) {
        C0239f9 c0239f9 = new C0239f9();
        C0213e9[] c0213e9Arr = new C0213e9[map.size()];
        int i = 0;
        for (Object obj : map.entrySet()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Map.Entry entry = (Map.Entry) obj;
            C0213e9 c0213e9 = new C0213e9();
            c0213e9.f967a = (String) entry.getKey();
            c0213e9.b = (byte[]) entry.getValue();
            c0213e9Arr[i] = c0213e9;
            i = i2;
        }
        c0239f9.f984a = c0213e9Arr;
        return MessageNano.toByteArray(c0239f9);
    }

    @Override
    public final Map<String, byte[]> toModel(byte[] bArr) {
        C0213e9[] c0213e9Arr = ((C0239f9) MessageNano.mergeFrom(new C0239f9(), bArr)).f984a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(c0213e9Arr.length), 16));
        for (C0213e9 c0213e9 : c0213e9Arr) {
            Pair pair = TuplesKt.to(c0213e9.f967a, c0213e9.b);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }
}
