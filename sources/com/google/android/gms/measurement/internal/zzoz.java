package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
import java.util.concurrent.Callable;
final class zzoz implements Callable {
    final zzr zza;
    final zzpg zzb;

    zzoz(zzpg zzpgVar, zzr zzrVar) {
        this.zza = zzrVar;
        Objects.requireNonNull(zzpgVar);
        this.zzb = zzpgVar;
    }

    @Override
    public final Object call() throws Exception {
        zzr zzrVar = this.zza;
        zzpg zzpgVar = this.zzb;
        zzjl zzB = zzpgVar.zzB((String) Preconditions.checkNotNull(zzrVar.zza));
        zzjk zzjkVar = zzjk.ANALYTICS_STORAGE;
        if (zzB.zzo(zzjkVar) && zzjl.zzf(zzrVar.zzs, 100).zzo(zzjkVar)) {
            return zzpgVar.zzap(zzrVar).zzd();
        }
        zzpgVar.zzaW().zzk().zza("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
