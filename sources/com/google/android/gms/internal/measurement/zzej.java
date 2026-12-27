package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
final class zzej extends zzeo {
    final zzep zza;
    final zzez zzb;

    zzej(zzez zzezVar, zzep zzepVar) {
        super(zzezVar, true);
        this.zza = zzepVar;
        Objects.requireNonNull(zzezVar);
        this.zzb = zzezVar;
    }

    @Override
    final void zza() throws RemoteException {
        ((zzcp) Preconditions.checkNotNull(this.zzb.zzS())).setEventInterceptor(this.zza);
    }
}
