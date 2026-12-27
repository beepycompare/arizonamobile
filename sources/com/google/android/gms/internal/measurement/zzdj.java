package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
final class zzdj extends zzeo {
    final String zza;
    final zzez zzb;

    zzdj(zzez zzezVar, String str) {
        super(zzezVar, true);
        this.zza = str;
        Objects.requireNonNull(zzezVar);
        this.zzb = zzezVar;
    }

    @Override
    final void zza() throws RemoteException {
        ((zzcp) Preconditions.checkNotNull(this.zzb.zzS())).setUserId(this.zza, this.zzi);
    }
}
