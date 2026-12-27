package io.appmetrica.analytics.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.BiConsumer;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
public final class G2 extends BroadcastReceiver {
    public final BiConsumer f560a;
    public final ICommonExecutor b;

    public G2(C0104a3 c0104a3, ICommonExecutor iCommonExecutor) {
        this.f560a = c0104a3;
        this.b = iCommonExecutor;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        this.b.execute(new F2(this, context, intent));
    }
}
