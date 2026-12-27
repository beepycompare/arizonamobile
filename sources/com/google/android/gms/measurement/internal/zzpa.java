package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
final class zzpa implements Runnable {
    final String zza;
    final String zzb;
    final Bundle zzc;
    final zzpb zzd;

    zzpa(zzpb zzpbVar, String str, String str2, Bundle bundle) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = bundle;
        Objects.requireNonNull(zzpbVar);
        this.zzd = zzpbVar;
    }

    @Override
    public final void run() {
        zzpg zzpgVar = this.zzd.zza;
        zzpp zzt = zzpgVar.zzt();
        long currentTimeMillis = zzpgVar.zzba().currentTimeMillis();
        long elapsedRealtime = zzpgVar.zzd().zzp(null, zzfy.zzbe) ? zzpgVar.zzba().elapsedRealtime() : 0L;
        Bundle bundle = this.zzc;
        String str = this.zzb;
        String str2 = this.zza;
        zzpgVar.zzD((zzbh) Preconditions.checkNotNull(zzt.zzaf(str2, str, bundle, "auto", currentTimeMillis, elapsedRealtime, false, true)), str2);
    }
}
