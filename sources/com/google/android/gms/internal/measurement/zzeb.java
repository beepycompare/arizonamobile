package com.google.android.gms.internal.measurement;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
final class zzeb implements ThreadFactory {
    private final ThreadFactory zza;

    zzeb(zzez zzezVar) {
        Objects.requireNonNull(zzezVar);
        this.zza = Executors.defaultThreadFactory();
    }

    @Override
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.zza.newThread(runnable);
        newThread.setName("ScionFrontendApi");
        return newThread;
    }
}
