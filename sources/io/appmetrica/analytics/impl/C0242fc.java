package io.appmetrica.analytics.impl;
public final class C0242fc implements InterfaceC0152c {
    public final InterfaceC0308i0 f985a;
    public final C0280go b = new C0280go();

    public C0242fc(InterfaceC0308i0 interfaceC0308i0) {
        this.f985a = interfaceC0308i0;
    }

    public static final void a(C0242fc c0242fc, X x) {
        c0242fc.f985a.a(x);
    }

    @Override
    public final void onAppNotResponding() {
        StackTraceElement[] stackTraceElementArr;
        C0280go c0280go = this.b;
        Thread a2 = c0280go.f1010a.a();
        try {
            stackTraceElementArr = c0280go.f1010a.b();
            if (stackTraceElementArr == null) {
                try {
                    stackTraceElementArr = a2.getStackTrace();
                } catch (SecurityException unused) {
                }
            }
        } catch (SecurityException unused2) {
            stackTraceElementArr = null;
        }
        final X x = new X((Zn) c0280go.b.apply(a2, stackTraceElementArr), c0280go.a(a2, null), c0280go.c.a());
        ((U9) C0570s4.l().c.a()).b.post(new Runnable() {
            @Override
            public final void run() {
                C0242fc.a(C0242fc.this, x);
            }
        });
    }
}
