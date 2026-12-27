package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleRegistry;
import java.util.Collection;
public final class C0462o extends R7 implements ActivityLifecycleRegistry {
    public Application f1126a;
    public volatile EnumC0436n b = EnumC0436n.d;
    public final Sa c = new Sa(true);

    public final synchronized void a(Context context) {
        if (this.f1126a == null) {
            try {
                this.f1126a = (Application) context.getApplicationContext();
            } catch (Throwable unused) {
            }
        }
        b();
    }

    public final synchronized void b() {
        EnumC0436n enumC0436n = this.b;
        EnumC0436n enumC0436n2 = EnumC0436n.b;
        if (enumC0436n != enumC0436n2 && !this.c.f767a.isEmpty()) {
            if (this.f1126a == null) {
                this.b = EnumC0436n.c;
                return;
            }
            this.b = enumC0436n2;
            this.f1126a.registerActivityLifecycleCallbacks(this);
        }
    }

    public final synchronized void c() {
        if (this.b == EnumC0436n.b && this.c.f767a.isEmpty()) {
            this.b = EnumC0436n.d;
            Application application = this.f1126a;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(this);
            }
        }
    }

    @Override
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        a(activity, ActivityEvent.CREATED);
    }

    @Override
    public final void onActivityDestroyed(Activity activity) {
        a(activity, ActivityEvent.DESTROYED);
    }

    @Override
    public final void onActivityPaused(Activity activity) {
        a(activity, ActivityEvent.PAUSED);
    }

    @Override
    public final void onActivityResumed(Activity activity) {
        a(activity, ActivityEvent.RESUMED);
    }

    @Override
    public final void onActivityStarted(Activity activity) {
        a(activity, ActivityEvent.STARTED);
    }

    @Override
    public final void onActivityStopped(Activity activity) {
        a(activity, ActivityEvent.STOPPED);
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void registerListener(io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener r5, io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent... r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            if (r6 == 0) goto L6
            int r0 = r6.length     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto La
        L6:
            io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent[] r6 = io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent.values()     // Catch: java.lang.Throwable -> L1d
        La:
            int r0 = r6.length     // Catch: java.lang.Throwable -> L1d
            r1 = 0
        Lc:
            if (r1 >= r0) goto L18
            r2 = r6[r1]     // Catch: java.lang.Throwable -> L1d
            io.appmetrica.analytics.impl.Sa r3 = r4.c     // Catch: java.lang.Throwable -> L1d
            r3.a(r2, r5)     // Catch: java.lang.Throwable -> L1d
            int r1 = r1 + 1
            goto Lc
        L18:
            r4.b()     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)
            return
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0462o.registerListener(io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener, io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent[]):void");
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void unregisterListener(io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener r7, io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent... r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            if (r8 == 0) goto L6
            int r0 = r8.length     // Catch: java.lang.Throwable -> L3e
            if (r0 != 0) goto La
        L6:
            io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent[] r8 = io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent.values()     // Catch: java.lang.Throwable -> L3e
        La:
            int r0 = r8.length     // Catch: java.lang.Throwable -> L3e
            r1 = 0
        Lc:
            if (r1 >= r0) goto L39
            r2 = r8[r1]     // Catch: java.lang.Throwable -> L3e
            io.appmetrica.analytics.impl.Sa r3 = r6.c     // Catch: java.lang.Throwable -> L3e
            java.util.HashMap r4 = r3.f767a     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r4 = r4.get(r2)     // Catch: java.lang.Throwable -> L3e
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> L3e
            if (r4 == 0) goto L36
            boolean r5 = r4.remove(r7)     // Catch: java.lang.Throwable -> L3e
            if (r5 == 0) goto L36
            boolean r5 = r4.isEmpty()     // Catch: java.lang.Throwable -> L3e
            if (r5 == 0) goto L31
            boolean r5 = r3.b     // Catch: java.lang.Throwable -> L3e
            if (r5 == 0) goto L31
            java.util.HashMap r3 = r3.f767a     // Catch: java.lang.Throwable -> L3e
            r3.remove(r2)     // Catch: java.lang.Throwable -> L3e
        L31:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3e
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L3e
        L36:
            int r1 = r1 + 1
            goto Lc
        L39:
            r6.c()     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r6)
            return
        L3e:
            r7 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L3e
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0462o.unregisterListener(io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener, io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent[]):void");
    }

    public final synchronized void a(Application application) {
        if (this.f1126a == null) {
            this.f1126a = application;
        }
        b();
    }

    public final EnumC0436n a() {
        return this.b;
    }

    public final void a(Activity activity, ActivityEvent activityEvent) {
        Collection<ActivityLifecycleListener> collection;
        synchronized (this) {
            collection = (Collection) this.c.f767a.get(activityEvent);
        }
        if (collection != null) {
            for (ActivityLifecycleListener activityLifecycleListener : collection) {
                activityLifecycleListener.onEvent(activity, activityEvent);
            }
        }
    }
}
