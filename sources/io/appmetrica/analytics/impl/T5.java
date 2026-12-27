package io.appmetrica.analytics.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;
public final class T5 implements ActivityLifecycleListener {
    public final U5 f775a;

    public T5(U5 u5) {
        this.f775a = u5;
    }

    @Override
    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        int i = S5.f763a[activityEvent.ordinal()];
        if (i == 1) {
            this.f775a.b.resumeSession();
        } else if (i != 2) {
        } else {
            this.f775a.b.pauseSession();
        }
    }
}
