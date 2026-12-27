package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import java.util.Objects;
final class zzkt implements Runnable {
    final zzba zza;
    final zzlj zzb;

    zzkt(zzlj zzljVar, zzba zzbaVar) {
        this.zza = zzbaVar;
        Objects.requireNonNull(zzljVar);
        this.zzb = zzljVar;
    }

    @Override
    public final void run() {
        zzlj zzljVar = this.zzb;
        zzic zzicVar = zzljVar.zzu;
        zzhh zzd = zzicVar.zzd();
        zzic zzicVar2 = zzd.zzu;
        zzd.zzg();
        zzba zzj = zzd.zzj();
        zzba zzbaVar = this.zza;
        if (zzjl.zzu(zzbaVar.zzb(), zzj.zzb())) {
            SharedPreferences.Editor edit = zzd.zzd().edit();
            edit.putString("dma_consent_settings", zzbaVar.zze());
            edit.apply();
            zzicVar.zzaW().zzk().zzb("Setting DMA consent(FE)", zzbaVar);
            zzic zzicVar3 = zzljVar.zzu;
            if (zzicVar3.zzt().zzP()) {
                zzicVar3.zzt().zzl();
                return;
            } else {
                zzicVar3.zzt().zzj(false);
                return;
            }
        }
        zzicVar.zzaW().zzi().zzb("Lower precedence consent source ignored, proposed source", Integer.valueOf(zzbaVar.zzb()));
    }
}
