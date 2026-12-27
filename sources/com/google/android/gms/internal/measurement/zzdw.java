package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
final class zzdw extends zzeo {
    final zzcm zza;
    final zzez zzb;

    zzdw(zzez zzezVar, zzcm zzcmVar) {
        super(zzezVar, true);
        this.zza = zzcmVar;
        Objects.requireNonNull(zzezVar);
        this.zzb = zzezVar;
    }

    @Override
    final void zza() throws RemoteException {
        ((zzcp) Preconditions.checkNotNull(this.zzb.zzS())).generateEventId(this.zza);
    }

    @Override
    protected final void zzb() {
        this.zza.zzb(null);
    }
}
