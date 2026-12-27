package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.coreapi.internal.control.ToggleObserver;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
public final class C0630uc implements InterfaceC0552rc, ToggleObserver {
    public final ArrayList f1237a = new ArrayList();
    public final IHandlerExecutor b = Na.k().w().c();
    public C0461no c;
    public boolean d;

    public final void a(Toggle toggle) {
        C0461no c0461no = new C0461no(toggle);
        this.c = c0461no;
        c0461no.c.registerObserver(this, true);
    }

    public final void b(Object obj) {
        C0461no c0461no = this.c;
        if (c0461no == null) {
            Intrinsics.throwUninitializedPropertyAccessException("togglesHolder");
            c0461no = null;
        }
        c0461no.b.b(obj);
    }

    @Override
    public final void onStateChanged(final boolean z) {
        this.b.execute(new Runnable() {
            @Override
            public final void run() {
                C0630uc.a(C0630uc.this, z);
            }
        });
    }

    public final void a(final LocationControllerObserver locationControllerObserver, final boolean z) {
        this.b.execute(new Runnable() {
            @Override
            public final void run() {
                C0630uc.a(C0630uc.this, locationControllerObserver, z);
            }
        });
    }

    public static final void a(C0630uc c0630uc, LocationControllerObserver locationControllerObserver, boolean z) {
        c0630uc.f1237a.add(locationControllerObserver);
        if (z) {
            if (c0630uc.d) {
                locationControllerObserver.startLocationTracking();
            } else {
                locationControllerObserver.stopLocationTracking();
            }
        }
    }

    public static final void a(C0630uc c0630uc, boolean z) {
        if (c0630uc.d != z) {
            c0630uc.d = z;
            Function1 function1 = z ? C0578sc.f1203a : C0604tc.f1221a;
            for (LocationControllerObserver locationControllerObserver : c0630uc.f1237a) {
                function1.invoke(locationControllerObserver);
            }
        }
    }

    public final void a(Object obj) {
        C0461no c0461no = this.c;
        if (c0461no == null) {
            Intrinsics.throwUninitializedPropertyAccessException("togglesHolder");
            c0461no = null;
        }
        c0461no.b.a(obj);
    }

    public final void a(boolean z) {
        C0461no c0461no = this.c;
        if (c0461no == null) {
            Intrinsics.throwUninitializedPropertyAccessException("togglesHolder");
            c0461no = null;
        }
        c0461no.f1128a.a(z);
    }
}
