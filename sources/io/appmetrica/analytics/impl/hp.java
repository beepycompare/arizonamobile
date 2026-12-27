package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.toggle.SimpleThreadSafeToggle;
import java.util.WeakHashMap;
public final class hp extends SimpleThreadSafeToggle {
    public final WeakHashMap f1031a;

    public hp() {
        super(false, "[WakelocksToggle]");
        this.f1031a = new WeakHashMap();
    }

    public final synchronized void a(Object obj) {
        this.f1031a.put(obj, null);
        if (this.f1031a.size() == 1) {
            updateState(true);
        }
    }

    public final synchronized void b(Object obj) {
        this.f1031a.remove(obj);
        if (this.f1031a.isEmpty()) {
            updateState(false);
        }
    }
}
