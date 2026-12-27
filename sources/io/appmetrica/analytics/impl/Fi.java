package io.appmetrica.analytics.impl;

import java.util.Map;
public final class Fi implements Vo {
    public final Map f556a;

    public Fi(Map<String, ?> map) {
        this.f556a = map;
    }

    @Override
    public final To a(String str) {
        if (this.f556a.containsKey(str)) {
            return new To(this, false, String.format("Failed to activate AppMetrica with provided apiKey ApiKey %s has already been used by another reporter.", str));
        }
        return new To(this, true, "");
    }
}
