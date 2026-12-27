package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
public final class Pd implements Converter {
    public final Zk f720a = Na.k().p();

    @Override
    public final Um[] fromModel(Map<String, ? extends Object> map) {
        Um um;
        Map<String, C0735yd> b = this.f720a.b();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            C0735yd c0735yd = b.get(key);
            if (c0735yd == null || value == null) {
                um = null;
            } else {
                um = new Um();
                um.f802a = key;
                um.b = (byte[]) c0735yd.c.fromModel(value);
            }
            if (um != null) {
                arrayList.add(um);
            }
        }
        return (Um[]) arrayList.toArray(new Um[0]);
    }

    @Override
    public final Map<String, Object> toModel(Um[] umArr) {
        Map<String, C0735yd> b = this.f720a.b();
        ArrayList arrayList = new ArrayList();
        for (Um um : umArr) {
            C0735yd c0735yd = b.get(um.f802a);
            Pair pair = c0735yd != null ? TuplesKt.to(um.f802a, c0735yd.c.toModel(um.b)) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }
}
