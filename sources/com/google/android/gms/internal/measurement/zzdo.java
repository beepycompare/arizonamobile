package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
final class zzdo extends zzeo {
    final long zza;
    final zzez zzb;

    zzdo(zzez zzezVar, long j) {
        super(zzezVar, true);
        this.zza = j;
        Objects.requireNonNull(zzezVar);
        this.zzb = zzezVar;
    }

    @Override
    final void zza() throws RemoteException {
        ((zzcp) Preconditions.checkNotNull(this.zzb.zzS())).setSessionTimeoutDuration(this.zza);
    }
}
