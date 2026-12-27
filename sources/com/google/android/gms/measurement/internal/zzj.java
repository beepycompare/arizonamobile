package com.google.android.gms.measurement.internal;

import java.util.Objects;
final class zzj implements Runnable {
    final com.google.android.gms.internal.measurement.zzcs zza;
    final zzbh zzb;
    final String zzc;
    final AppMeasurementDynamiteService zzd;

    zzj(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.zzcs zzcsVar, zzbh zzbhVar, String str) {
        this.zza = zzcsVar;
        this.zzb = zzbhVar;
        this.zzc = str;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.zzd = appMeasurementDynamiteService;
    }

    @Override
    public final void run() {
        this.zzd.zza.zzt().zzN(this.zza, this.zzb, this.zzc);
    }
}
