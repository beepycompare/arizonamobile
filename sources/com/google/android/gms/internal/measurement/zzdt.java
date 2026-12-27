package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
final class zzdt extends zzeo {
    final Runnable zza;
    final zzez zzb;

    zzdt(zzez zzezVar, Runnable runnable) {
        super(zzezVar, true);
        this.zza = runnable;
        Objects.requireNonNull(zzezVar);
        this.zzb = zzezVar;
    }

    @Override
    final void zza() throws RemoteException {
        ((zzcp) Preconditions.checkNotNull(this.zzb.zzS())).retrieveAndUploadBatches(new zzds(this, this.zza));
    }
}
