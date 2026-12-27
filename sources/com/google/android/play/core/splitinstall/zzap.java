package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.List;
final class zzap extends com.google.android.play.core.splitinstall.internal.zzv {
    final List zza;
    final TaskCompletionSource zzb;
    final zzbc zzc;

    zzap(zzbc zzbcVar, TaskCompletionSource taskCompletionSource, List list, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.zzc = zzbcVar;
        this.zza = list;
        this.zzb = taskCompletionSource2;
    }

    @Override
    protected final void zzc() {
        com.google.android.play.core.splitinstall.internal.zzu zzuVar;
        String str;
        Bundle zzo;
        try {
            ?? zze = this.zzc.zza.zze();
            str = this.zzc.zzd;
            ArrayList zzm = zzbc.zzm(this.zza);
            zzo = zzbc.zzo();
            zze.zzf(str, zzm, zzo, new zzaw(this.zzc, this.zzb));
        } catch (RemoteException e) {
            zzuVar = zzbc.zzb;
            zzuVar.zzc(e, "deferredLanguageUninstall(%s)", this.zza);
            this.zzb.trySetException(new RuntimeException(e));
        }
    }
}
