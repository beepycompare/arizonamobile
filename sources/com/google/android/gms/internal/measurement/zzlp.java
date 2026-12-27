package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.Executors;
final class zzlp implements Supplier {
    static final zzlp zza = new zzlp();

    private zzlp() {
    }

    @Override
    public final Object get() {
        int i = zzlk.zza;
        return MoreExecutors.listeningDecorator(Executors.newSingleThreadScheduledExecutor(zzlo.zza));
    }
}
