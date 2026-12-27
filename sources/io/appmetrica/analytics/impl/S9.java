package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider;
import java.util.concurrent.Executor;
public final class S9 implements ExecutorProvider {
    public final Mk f769a;
    public final IHandlerExecutor b;

    public S9() {
        Mk w = Na.k().w();
        this.f769a = w;
        this.b = w.c();
    }

    @Override
    public final IHandlerExecutor getDefaultExecutor() {
        return this.f769a.a();
    }

    @Override
    public final InterruptionSafeThread getInterruptionThread(String str, String str2, Runnable runnable) {
        return new InterruptionSafeThread(runnable, (str + '-' + str2) + "-" + Zd.f878a.incrementAndGet());
    }

    @Override
    public final IHandlerExecutor getModuleExecutor() {
        return this.b;
    }

    @Override
    public final Executor getReportRunnableExecutor() {
        return this.f769a.f();
    }

    @Override
    public final IHandlerExecutor getSupportIOExecutor() {
        return this.f769a.g();
    }

    @Override
    public final Executor getUiExecutor() {
        Mk mk = this.f769a;
        if (mk.h == null) {
            synchronized (mk) {
                if (mk.h == null) {
                    mk.f675a.getClass();
                    mk.h = new Kk(new Handler(Looper.getMainLooper()));
                }
            }
        }
        return mk.h;
    }
}
