package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.toggle.SimpleThreadSafeToggle;
import java.util.WeakHashMap;
public final class hp extends SimpleThreadSafeToggle {
    public final WeakHashMap f1028a;

    public hp() {
        super(false, "[WakelocksToggle]");
        this.f1028a = new WeakHashMap();
    }

    public final synchronized void a(Object obj) {
        this.f1028a.put(obj, null);
        if (this.f1028a.size() == 1) {
            updateState(true);
        }
    }

    public final synchronized void b(Object obj) {
        this.f1028a.remove(obj);
        if (this.f1028a.isEmpty()) {
            updateState(false);
        }
    }
}
