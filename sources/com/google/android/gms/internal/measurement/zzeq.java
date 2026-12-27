package com.google.android.gms.internal.measurement;

import android.os.Bundle;
final class zzeq extends zzcx {
    private final com.google.android.gms.measurement.internal.zzjq zza;

    zzeq(com.google.android.gms.measurement.internal.zzjq zzjqVar) {
        this.zza = zzjqVar;
    }

    @Override
    public final void zze(String str, String str2, Bundle bundle, long j) {
        this.zza.onEvent(str, str2, bundle, j);
    }

    @Override
    public final int zzf() {
        return System.identityHashCode(this.zza);
    }
}
