package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
public final class C0129b2 implements Thread.UncaughtExceptionHandler {
    public static final AtomicBoolean e = new AtomicBoolean();
    public final InterfaceC0293hb f902a;
    public final J6 b = C0570s4.l().n();
    public final F6 c = new F6();
    public final C0280go d = new C0280go();

    public C0129b2(A6 a6) {
        this.f902a = a6;
    }

    @Override
    public final void uncaughtException(Thread thread, Throwable th) {
        StackTraceElement[] stackTraceElementArr;
        try {
            e.set(true);
            InterfaceC0293hb interfaceC0293hb = this.f902a;
            Zn apply = this.c.apply(thread);
            C0280go c0280go = this.d;
            Thread a2 = c0280go.f1007a.a();
            ArrayList a3 = c0280go.a(a2, thread);
            if (thread != a2) {
                try {
                    stackTraceElementArr = c0280go.f1007a.b();
                    if (stackTraceElementArr == null) {
                        try {
                            stackTraceElementArr = a2.getStackTrace();
                        } catch (SecurityException unused) {
                        }
                    }
                } catch (SecurityException unused2) {
                    stackTraceElementArr = null;
                }
                a3.add(0, (Zn) c0280go.b.apply(a2, stackTraceElementArr));
            }
            interfaceC0293hb.a(th, new X(apply, a3, this.b.f611a.a()));
        } catch (Throwable th2) {
            LoggerStorage.getMainPublicOrAnonymousLogger().error(th2, th2.getMessage(), new Object[0]);
        }
    }
}
