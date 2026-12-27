package com.google.android.gms.tasks;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
final class zzk implements Runnable {
    final Task zza;
    final zzl zzb;

    zzk(zzl zzlVar, Task task) {
        this.zza = task;
        Objects.requireNonNull(zzlVar);
        this.zzb = zzlVar;
    }

    @Override
    public final void run() {
        zzl zzlVar = this.zzb;
        synchronized (zzlVar.zzc()) {
            if (zzlVar.zzd() != null) {
                zzlVar.zzd().onFailure((Exception) Preconditions.checkNotNull(this.zza.getException()));
            }
        }
    }
}
