package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Objects;
final class zzdf extends zzeo {
    final String zza;
    final String zzb;
    final Object zzc;
    final boolean zzd;
    final zzez zze;

    zzdf(zzez zzezVar, String str, String str2, Object obj, boolean z) {
        super(zzezVar, true);
        this.zza = str;
        this.zzb = str2;
        this.zzc = obj;
        this.zzd = z;
        Objects.requireNonNull(zzezVar);
        this.zze = zzezVar;
    }

    @Override
    final void zza() throws RemoteException {
        ((zzcp) Preconditions.checkNotNull(this.zze.zzS())).setUserProperty(this.zza, this.zzb, ObjectWrapper.wrap(this.zzc), this.zzd, this.zzi);
    }
}
