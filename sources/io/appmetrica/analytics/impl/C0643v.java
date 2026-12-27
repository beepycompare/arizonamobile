package io.appmetrica.analytics.impl;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import org.json.JSONArray;
public final class C0643v implements InterfaceC0695x {
    public final String f1246a = "yandex";

    public final String a() {
        try {
            return new JSONArray((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(this.f1246a), (Iterable) C0570s4.l().m().a())).toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
