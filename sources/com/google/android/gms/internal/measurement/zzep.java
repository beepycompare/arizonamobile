package com.google.android.gms.internal.measurement;

import android.os.Bundle;
final class zzep extends zzcx {
    private final com.google.android.gms.measurement.internal.zzjp zza;

    zzep(com.google.android.gms.measurement.internal.zzjp zzjpVar) {
        this.zza = zzjpVar;
    }

    @Override
    public final void zze(String str, String str2, Bundle bundle, long j) {
        this.zza.interceptEvent(str, str2, bundle, j);
    }

    @Override
    public final int zzf() {
        return System.identityHashCode(this.zza);
    }
}
