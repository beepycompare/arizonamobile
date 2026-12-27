package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.Iterator;
public final class C0232f2 implements ActivityLifecycleListener {
    public final ArrayList f977a = new ArrayList();
    public volatile Q7 b = null;

    public final void a(Q7 q7) {
        ArrayList a2;
        synchronized (this) {
            this.b = q7;
            a2 = a();
        }
        Iterator it = a2.iterator();
        while (it.hasNext()) {
            ((Be) it.next()).consume(q7);
        }
    }

    public final void b() {
        C0570s4.l().e.registerListener(this, ActivityEvent.CREATED);
    }

    public final void c() {
        C0570s4.l().e.unregisterListener(this, ActivityEvent.CREATED);
    }

    @Override
    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        Intent intent = (Intent) SystemServiceUtils.accessSystemServiceSafely(activity, "getting intent", "activity", new C0181d2());
        String dataString = intent == null ? null : intent.getDataString();
        if (StringUtils.isNullOrEmpty(dataString)) {
            return;
        }
        C0206e2 c0206e2 = new C0206e2(dataString);
        synchronized (this) {
            Q7 q7 = this.b;
            if (q7 == null) {
                this.f977a.add(c0206e2);
            } else {
                ((U9) C0570s4.l().c.a()).b.post(new RunnableC0155c2(c0206e2, q7));
            }
        }
    }

    public final synchronized ArrayList a() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.f977a);
        this.f977a.clear();
        return arrayList;
    }
}
