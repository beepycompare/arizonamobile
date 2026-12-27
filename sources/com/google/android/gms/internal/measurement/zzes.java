package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
final class zzes extends zzeo {
    final Activity zza;
    final zzey zzb;

    zzes(zzey zzeyVar, Activity activity) {
        super(zzeyVar.zza, true);
        this.zza = activity;
        Objects.requireNonNull(zzeyVar);
        this.zzb = zzeyVar;
    }

    @Override
    final void zza() throws RemoteException {
        ((zzcp) Preconditions.checkNotNull(this.zzb.zza.zzS())).onActivityStartedByScionActivityInfo(zzdd.zza(this.zza), this.zzj);
    }
}
