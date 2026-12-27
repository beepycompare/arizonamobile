package com.google.android.gms.internal.measurement;

import java.util.Objects;
final class zzds extends zzcu {
    final Runnable zza;

    zzds(zzdt zzdtVar, Runnable runnable) {
        this.zza = runnable;
        Objects.requireNonNull(zzdtVar);
    }

    @Override
    public final void zze() {
        this.zza.run();
    }
}
