package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
final class zzdy extends zzeo {
    final zzcm zza;
    final zzez zzb;

    zzdy(zzez zzezVar, zzcm zzcmVar) {
        super(zzezVar, true);
        this.zza = zzcmVar;
        Objects.requireNonNull(zzezVar);
        this.zzb = zzezVar;
    }

    @Override
    final void zza() throws RemoteException {
        ((zzcp) Preconditions.checkNotNull(this.zzb.zzS())).getCurrentScreenClass(this.zza);
    }

    @Override
    protected final void zzb() {
        this.zza.zzb(null);
    }
}
