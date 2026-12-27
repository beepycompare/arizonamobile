package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
final class zzdg extends zzeo {
    final Bundle zza;
    final zzez zzb;

    zzdg(zzez zzezVar, Bundle bundle) {
        super(zzezVar, true);
        this.zza = bundle;
        Objects.requireNonNull(zzezVar);
        this.zzb = zzezVar;
    }

    @Override
    final void zza() throws RemoteException {
        ((zzcp) Preconditions.checkNotNull(this.zzb.zzS())).setConditionalUserProperty(this.zza, this.zzi);
    }
}
