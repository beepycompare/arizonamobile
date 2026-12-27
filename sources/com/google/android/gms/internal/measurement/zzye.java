package com.google.android.gms.internal.measurement;

import java.util.Objects;
final class zzye implements Runnable {
    final zzyd zza;
    final zzyf zzb;

    zzye(zzyf zzyfVar, zzyd zzydVar) {
        this.zza = zzydVar;
        Objects.requireNonNull(zzyfVar);
        this.zzb = zzyfVar;
    }

    @Override
    public final void run() {
        this.zzb.zzc().remove(this.zza);
    }
}
