package io.appmetrica.analytics.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;
import java.util.HashSet;
import java.util.Iterator;
public final class C0410m implements ActivityLifecycleListener {
    public final HashSet f1093a = new HashSet();

    public C0410m(C0462o c0462o) {
        c0462o.registerListener(this, new ActivityEvent[0]);
    }

    public final synchronized void a(InterfaceC0384l interfaceC0384l) {
        this.f1093a.add(interfaceC0384l);
    }

    @Override
    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        C0570s4.l().c.a().execute(new RunnableC0358k(this, activity));
    }

    public final void a(Activity activity) {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.f1093a);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((Cj) ((InterfaceC0384l) it.next())).a(activity);
        }
    }
}
