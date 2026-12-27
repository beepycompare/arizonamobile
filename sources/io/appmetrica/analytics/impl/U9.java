package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
public final class U9 implements IHandlerExecutor {
    public final Looper f792a;
    public final Handler b;
    public final Eb c;

    public U9(String str) {
        this(a(str));
    }

    public static Eb a(String str) {
        Eb eb = new Eb(str + "-" + Zd.f875a.incrementAndGet());
        eb.start();
        return eb;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.b.post(runnable);
    }

    @Override
    public final void executeDelayed(Runnable runnable, long j) {
        this.b.postDelayed(runnable, TimeUnit.MILLISECONDS.toMillis(j));
    }

    @Override
    public final Handler getHandler() {
        return this.b;
    }

    @Override
    public final Looper getLooper() {
        return this.f792a;
    }

    @Override
    public final boolean isRunning() {
        boolean z;
        Eb eb = this.c;
        synchronized (eb) {
            z = eb.f530a;
        }
        return z;
    }

    @Override
    public final void remove(Runnable runnable) {
        this.b.removeCallbacks(runnable);
    }

    @Override
    public final void removeAll() {
        this.b.removeCallbacksAndMessages(null);
    }

    @Override
    public final void stopRunning() {
        Eb eb = this.c;
        synchronized (eb) {
            eb.f530a = false;
            eb.interrupt();
        }
    }

    @Override
    public final <T> Future<T> submit(Callable<T> callable) {
        FutureTask futureTask = new FutureTask(callable);
        this.b.post(futureTask);
        return futureTask;
    }

    public U9(Eb eb) {
        this(eb, eb.getLooper(), new Handler(eb.getLooper()));
    }

    public U9(Eb eb, Looper looper, Handler handler) {
        this.c = eb;
        this.f792a = looper;
        this.b = handler;
    }

    @Override
    public final void executeDelayed(Runnable runnable, long j, TimeUnit timeUnit) {
        this.b.postDelayed(runnable, timeUnit.toMillis(j));
    }
}
