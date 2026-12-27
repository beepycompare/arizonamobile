package io.appmetrica.analytics.impl;

import android.os.Handler;
import java.util.concurrent.Executor;
public final class Kk implements Executor {
    public final Handler f638a;

    public Kk(Handler handler) {
        this.f638a = handler;
    }

    @Override
    public final void execute(Runnable runnable) {
        this.f638a.post(runnable);
    }
}
