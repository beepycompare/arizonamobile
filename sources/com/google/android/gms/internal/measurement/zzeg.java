package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
final class zzeg extends zzeo {
    final zzcm zza;
    final int zzb;
    final zzez zzc;

    zzeg(zzez zzezVar, zzcm zzcmVar, int i) {
        super(zzezVar, true);
        this.zza = zzcmVar;
        this.zzb = i;
        Objects.requireNonNull(zzezVar);
        this.zzc = zzezVar;
    }

    @Override
    final void zza() throws RemoteException {
        ((zzcp) Preconditions.checkNotNull(this.zzc.zzS())).getTestFlag(this.zza, this.zzb);
    }

    @Override
    protected final void zzb() {
        this.zza.zzb(null);
    }
}
