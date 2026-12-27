package com.google.android.gms.internal.appset;

import com.google.android.gms.common.util.DefaultClock;
final class zzj implements Runnable {
    final zzl zza;

    zzj(zzl zzlVar, zzi zziVar) {
        this.zza = zzlVar;
    }

    @Override
    public final void run() {
        long zza = this.zza.zza();
        if (zza == -1 || DefaultClock.getInstance().currentTimeMillis() <= zza) {
            return;
        }
        zzl.zze(zzl.zzb(this.zza));
    }
}
