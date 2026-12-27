package io.appmetrica.analytics.identifiers.impl;

import com.adjust.sdk.Constants;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
public final class d {
    public final Map f408a;

    public d(Map map) {
        this.f408a = map;
    }

    public d() {
        this(MapsKt.mapOf(TuplesKt.to(Constants.REFERRER_API_GOOGLE, new h()), TuplesKt.to("huawei", new j()), TuplesKt.to("yandex", new q())));
    }
}
