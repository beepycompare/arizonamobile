package com.google.android.gms.tasks;

import java.util.concurrent.Executor;
import javax.annotation.Nullable;
final class zzj implements zzq {
    private final Executor zza;
    private final Object zzb = new Object();
    @Nullable
    private OnCompleteListener zzc;

    public zzj(Executor executor, OnCompleteListener onCompleteListener) {
        this.zza = executor;
        this.zzc = onCompleteListener;
    }

    @Override
    public final void zza(Task task) {
        synchronized (this.zzb) {
            if (this.zzc == null) {
                return;
            }
            this.zza.execute(new zzi(this, task));
        }
    }

    @Override
    public final void zzb() {
        synchronized (this.zzb) {
            this.zzc = null;
        }
    }

    final Object zzc() {
        return this.zzb;
    }

    final OnCompleteListener zzd() {
        return this.zzc;
    }
}
