package com.google.android.gms.measurement.internal;

import java.util.Objects;
final class zzi implements Runnable {
    final com.google.android.gms.internal.measurement.zzcs zza;
    final AppMeasurementDynamiteService zzb;

    zzi(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.zzcs zzcsVar) {
        this.zza = zzcsVar;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.zzb = appMeasurementDynamiteService;
    }

    @Override
    public final void run() {
        this.zzb.zza.zzt().zzD(this.zza);
    }
}
