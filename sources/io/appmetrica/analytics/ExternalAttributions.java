package io.appmetrica.analytics;

import io.appmetrica.analytics.impl.C0140bd;
import io.appmetrica.analytics.impl.EnumC0214ea;
import io.appmetrica.analytics.impl.Gb;
import io.appmetrica.analytics.impl.Ge;
import io.appmetrica.analytics.impl.Ke;
import java.util.Map;
import org.json.JSONObject;
public final class ExternalAttributions {
    public static ExternalAttribution adjust(Object obj) {
        if (obj == null) {
            return new Ge(EnumC0214ea.b);
        }
        return new Ke(EnumC0214ea.b, obj);
    }

    public static ExternalAttribution airbridge(Map<String, String> map) {
        if (map == null) {
            return new Ge(EnumC0214ea.e);
        }
        return new C0140bd(EnumC0214ea.e, map);
    }

    public static ExternalAttribution appsflyer(Map<String, Object> map) {
        if (map == null) {
            return new Ge(EnumC0214ea.f965a);
        }
        return new C0140bd(EnumC0214ea.f965a, map);
    }

    public static ExternalAttribution kochava(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new Ge(EnumC0214ea.c);
        }
        return new Gb(EnumC0214ea.c, jSONObject);
    }

    public static ExternalAttribution singular(Map<String, Object> map) {
        if (map == null) {
            return new Ge(EnumC0214ea.f);
        }
        return new C0140bd(EnumC0214ea.f, map);
    }

    public static ExternalAttribution tenjin(Map<String, String> map) {
        if (map == null) {
            return new Ge(EnumC0214ea.d);
        }
        return new C0140bd(EnumC0214ea.d, map);
    }
}
