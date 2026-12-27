package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
final class zzeh extends zzeo {
    final boolean zza;
    final zzez zzb;

    zzeh(zzez zzezVar, boolean z) {
        super(zzezVar, true);
        this.zza = z;
        Objects.requireNonNull(zzezVar);
        this.zzb = zzezVar;
    }

    @Override
    final void zza() throws RemoteException {
        ((zzcp) Preconditions.checkNotNull(this.zzb.zzS())).setDataCollectionEnabled(this.zza);
    }
}
