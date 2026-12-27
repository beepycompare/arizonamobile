package com.google.android.play.core.appupdate;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
final class zzm extends com.google.android.play.core.appupdate.internal.zzn {
    final String zza;
    final TaskCompletionSource zzb;
    final zzr zzc;

    zzm(zzr zzrVar, TaskCompletionSource taskCompletionSource, String str, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.zzc = zzrVar;
        this.zza = str;
        this.zzb = taskCompletionSource2;
    }

    @Override
    protected final void zza() {
        com.google.android.play.core.appupdate.internal.zzm zzmVar;
        String str;
        try {
            ?? zze = this.zzc.zza.zze();
            zzr zzrVar = this.zzc;
            str = zzrVar.zzd;
            zze.zzd(str, zzr.zzb(zzrVar, this.zza), new zzq(this.zzc, this.zzb, this.zza));
        } catch (RemoteException e) {
            zzmVar = zzr.zzb;
            zzmVar.zzc(e, "requestUpdateInfo(%s)", this.zza);
            this.zzb.trySetException(new RuntimeException(e));
        }
    }
}
