package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
final class zzdi extends zzeo {
    final String zza;
    final String zzb;
    final zzcm zzc;
    final zzez zzd;

    zzdi(zzez zzezVar, String str, String str2, zzcm zzcmVar) {
        super(zzezVar, true);
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzcmVar;
        Objects.requireNonNull(zzezVar);
        this.zzd = zzezVar;
    }

    @Override
    final void zza() throws RemoteException {
        ((zzcp) Preconditions.checkNotNull(this.zzd.zzS())).getConditionalUserProperties(this.zza, this.zzb, this.zzc);
    }

    @Override
    protected final void zzb() {
        this.zzc.zzb(null);
    }
}
