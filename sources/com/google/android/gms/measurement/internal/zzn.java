package com.google.android.gms.measurement.internal;

import java.util.Objects;
final class zzn implements Runnable {
    final com.google.android.gms.internal.measurement.zzcs zza;
    final AppMeasurementDynamiteService zzb;

    zzn(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.zzcs zzcsVar) {
        this.zza = zzcsVar;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.zzb = appMeasurementDynamiteService;
    }

    @Override
    public final void run() {
        AppMeasurementDynamiteService appMeasurementDynamiteService = this.zzb;
        appMeasurementDynamiteService.zza.zzk().zzas(this.zza, appMeasurementDynamiteService.zza.zzA());
    }
}
