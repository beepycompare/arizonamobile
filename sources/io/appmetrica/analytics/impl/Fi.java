package io.appmetrica.analytics.impl;

import java.util.Map;
public final class Fi implements Vo {
    public final Map f553a;

    public Fi(Map<String, ?> map) {
        this.f553a = map;
    }

    @Override
    public final To a(String str) {
        if (this.f553a.containsKey(str)) {
            return new To(this, false, String.format("Failed to activate AppMetrica with provided apiKey ApiKey %s has already been used by another reporter.", str));
        }
        return new To(this, true, "");
    }
}
