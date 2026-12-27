package com.google.android.play.core.splitinstall.internal;

import android.os.IBinder;
import java.util.List;
final class zzab extends zzv {
    final IBinder zza;
    final zzae zzb;

    zzab(zzae zzaeVar, IBinder iBinder) {
        this.zzb = zzaeVar;
        this.zza = iBinder;
    }

    @Override
    public final void zzc() {
        List<Runnable> list;
        List list2;
        this.zzb.zza.zzn = zzbn.zzb(this.zza);
        zzaf.zzq(this.zzb.zza);
        this.zzb.zza.zzh = false;
        list = this.zzb.zza.zze;
        for (Runnable runnable : list) {
            runnable.run();
        }
        list2 = this.zzb.zza.zze;
        list2.clear();
    }
}
