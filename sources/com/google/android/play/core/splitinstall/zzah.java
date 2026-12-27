package com.google.android.play.core.splitinstall;

import com.google.android.play.core.splitinstall.internal.zzca;
import com.google.android.play.core.splitinstall.internal.zzcb;
public final class zzah implements zzcb {
    private final zzac zza;
    private final zzcb zzb;

    public zzah(zzac zzacVar, zzcb zzcbVar) {
        this.zza = zzacVar;
        this.zzb = zzcbVar;
    }

    @Override
    public final Object zza() {
        zzl zzlVar = (zzl) this.zzb.zza();
        zzca.zza(zzlVar);
        return zzlVar;
    }
}
