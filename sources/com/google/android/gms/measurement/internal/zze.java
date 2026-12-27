package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
final class zze {
    private final zzji zza;

    zze(zzji zzjiVar) {
        this.zza = zzjiVar;
    }

    static zze zzc(String str) {
        zzji zzjiVar;
        if (!TextUtils.isEmpty(str) && str.length() <= 1) {
            zzjiVar = zzjl.zzj(str.charAt(0));
        } else {
            zzjiVar = zzji.UNINITIALIZED;
        }
        return new zze(zzjiVar);
    }

    final zzji zza() {
        return this.zza;
    }

    final String zzb() {
        return String.valueOf(zzjl.zzm(this.zza));
    }
}
