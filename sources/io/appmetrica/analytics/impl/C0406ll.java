package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
public final class C0406ll implements ProtobufConverter {
    @Override
    public final C0458nl fromModel(Map<String, byte[]> map) {
        C0458nl c0458nl = new C0458nl();
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            C0484ol c0484ol = new C0484ol();
            c0484ol.f1143a = entry.getKey().getBytes(Charsets.UTF_8);
            c0484ol.b = entry.getValue();
            arrayList.add(c0484ol);
        }
        c0458nl.f1127a = (C0484ol[]) arrayList.toArray(new C0484ol[0]);
        return c0458nl;
    }

    @Override
    public final Map<String, byte[]> toModel(C0458nl c0458nl) {
        C0484ol[] c0484olArr = c0458nl.f1127a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(c0484olArr.length), 16));
        for (C0484ol c0484ol : c0484olArr) {
            Pair pair = TuplesKt.to(new String(c0484ol.f1143a, Charsets.UTF_8), c0484ol.b);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }
}
