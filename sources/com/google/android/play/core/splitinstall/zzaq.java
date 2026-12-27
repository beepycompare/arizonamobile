package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
final class zzaq extends com.google.android.play.core.splitinstall.internal.zzv {
    final int zza;
    final TaskCompletionSource zzb;
    final zzbc zzc;

    zzaq(zzbc zzbcVar, TaskCompletionSource taskCompletionSource, int i, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.zzc = zzbcVar;
        this.zza = i;
        this.zzb = taskCompletionSource2;
    }

    @Override
    protected final void zzc() {
        com.google.android.play.core.splitinstall.internal.zzu zzuVar;
        String str;
        try {
            ?? zze = this.zzc.zza.zze();
            zzbc zzbcVar = this.zzc;
            str = zzbcVar.zzd;
            zze.zzh(str, this.zza, new zzay(zzbcVar, this.zzb));
        } catch (RemoteException e) {
            zzuVar = zzbc.zzb;
            zzuVar.zzc(e, "getSessionState(%d)", Integer.valueOf(this.zza));
            this.zzb.trySetException(new RuntimeException(e));
        }
    }
}
