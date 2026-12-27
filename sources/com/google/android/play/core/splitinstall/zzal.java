package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Collection;
final class zzal extends com.google.android.play.core.splitinstall.internal.zzv {
    final Collection zza;
    final Collection zzb;
    final com.google.android.play.core.splitinstall.internal.zzn zzc;
    final TaskCompletionSource zzd;
    final zzbc zze;

    zzal(zzbc zzbcVar, TaskCompletionSource taskCompletionSource, Collection collection, Collection collection2, com.google.android.play.core.splitinstall.internal.zzn zznVar, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.zze = zzbcVar;
        this.zza = collection;
        this.zzb = collection2;
        this.zzc = zznVar;
        this.zzd = taskCompletionSource2;
    }

    @Override
    protected final void zzc() {
        com.google.android.play.core.splitinstall.internal.zzu zzuVar;
        String str;
        ArrayList zzn = zzbc.zzn(this.zza);
        zzn.addAll(zzbc.zzm(this.zzb));
        try {
            this.zzc.zzb(2);
            ?? zze = this.zze.zza.zze();
            str = this.zze.zzd;
            zze.zzj(str, zzn, zzbc.zzb(this.zzc), new zzba(this.zze, this.zzd));
        } catch (RemoteException e) {
            zzuVar = zzbc.zzb;
            zzuVar.zzc(e, "startInstall(%s,%s)", this.zza, this.zzb);
            this.zzd.trySetException(new RuntimeException(e));
        }
    }
}
