package io.appmetrica.analytics.impl;

import android.os.Handler;
import java.util.concurrent.Executor;
public final class Kk implements Executor {
    public final Handler f635a;

    public Kk(Handler handler) {
        this.f635a = handler;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.f635a.post(runnable);
    }
}
