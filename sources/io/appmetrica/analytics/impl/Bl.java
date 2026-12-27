package io.appmetrica.analytics.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;
public final class Bl {
    public final C0462o f485a;
    public final C5 b;
    public final ActivityLifecycleListener c;
    public final ActivityLifecycleListener d;
    public final C0514q e;
    public final C0410m f;
    public boolean g;

    public Bl(C0462o c0462o, C0410m c0410m) {
        this(c0462o, c0410m, new C5(), new C0514q());
    }

    public final void a(final Activity activity, ActivityEvent activityEvent) {
        synchronized (this) {
            C5 c5 = this.b;
            Be be = new Be() {
                @Override
                public final void consume(Object obj) {
                    Bl.this.a(activity, (Jc) obj);
                }
            };
            c5.getClass();
            C0570s4.l().c.a().execute(new B5(c5, be));
        }
    }

    public final void b(final Activity activity, ActivityEvent activityEvent) {
        synchronized (this) {
            C5 c5 = this.b;
            Be be = new Be() {
                @Override
                public final void consume(Object obj) {
                    Bl.this.b(activity, (Jc) obj);
                }
            };
            c5.getClass();
            C0570s4.l().c.a().execute(new B5(c5, be));
        }
    }

    public Bl(C0462o c0462o, C0410m c0410m, C5 c5, C0514q c0514q) {
        this.g = false;
        this.f485a = c0462o;
        this.f = c0410m;
        this.b = c5;
        this.e = c0514q;
        this.c = new ActivityLifecycleListener() {
            @Override
            public final void onEvent(Activity activity, ActivityEvent activityEvent) {
                Bl.this.a(activity, activityEvent);
            }
        };
        this.d = new ActivityLifecycleListener() {
            @Override
            public final void onEvent(Activity activity, ActivityEvent activityEvent) {
                Bl.this.b(activity, activityEvent);
            }
        };
    }

    public final void b(Activity activity, Jc jc) {
        if (this.g && this.e.a(activity, EnumC0488p.PAUSED)) {
            jc.b(activity);
        }
    }

    public final void a(Activity activity, Jc jc) {
        if (this.g && this.e.a(activity, EnumC0488p.RESUMED)) {
            jc.a(activity);
        }
    }

    public final synchronized EnumC0436n a() {
        if (!this.g) {
            this.f485a.registerListener(this.c, ActivityEvent.RESUMED);
            this.f485a.registerListener(this.d, ActivityEvent.PAUSED);
            this.g = true;
        }
        return this.f485a.b;
    }
}
