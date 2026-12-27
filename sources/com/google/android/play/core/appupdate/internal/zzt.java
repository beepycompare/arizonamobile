package com.google.android.play.core.appupdate.internal;

import android.os.IBinder;
import java.util.List;
final class zzt extends zzn {
    final IBinder zza;
    final zzw zzb;

    zzt(zzw zzwVar, IBinder iBinder) {
        this.zzb = zzwVar;
        this.zza = iBinder;
    }

    @Override
    public final void zza() {
        List<Runnable> list;
        List list2;
        this.zzb.zza.zzn = zze.zzb(this.zza);
        zzx.zzq(this.zzb.zza);
        this.zzb.zza.zzh = false;
        list = this.zzb.zza.zze;
        for (Runnable runnable : list) {
            runnable.run();
        }
        list2 = this.zzb.zza.zze;
        list2.clear();
    }
}
