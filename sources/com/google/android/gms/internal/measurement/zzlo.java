package com.google.android.gms.internal.measurement;

import java.util.concurrent.ThreadFactory;
final class zzlo implements ThreadFactory {
    static final zzlo zza = new zzlo();

    private zzlo() {
    }

    @Override
    public final Thread newThread(Runnable runnable) {
        int i = zzlk.zza;
        return new Thread(runnable, "ProcessStablePhenotypeFlag");
    }
}
