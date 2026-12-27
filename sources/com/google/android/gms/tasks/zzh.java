package com.google.android.gms.tasks;

import java.util.concurrent.Executor;
import javax.annotation.Nullable;
final class zzh implements zzq {
    private final Executor zza;
    private final Object zzb = new Object();
    @Nullable
    private OnCanceledListener zzc;

    public zzh(Executor executor, OnCanceledListener onCanceledListener) {
        this.zza = executor;
        this.zzc = onCanceledListener;
    }

    @Override
    public final void zza(Task task) {
        if (task.isCanceled()) {
            synchronized (this.zzb) {
                if (this.zzc == null) {
                    return;
                }
                this.zza.execute(new zzg(this));
            }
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

    final OnCanceledListener zzd() {
        return this.zzc;
    }
}
