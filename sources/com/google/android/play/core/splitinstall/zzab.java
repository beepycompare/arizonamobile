package com.google.android.play.core.splitinstall;

import com.google.android.play.core.splitinstall.internal.zzcb;
public final class zzab implements zzcb {
    private final zzcb zza;
    private final zzcb zzb;
    private final zzcb zzc;
    private final zzcb zzd;

    public zzab(zzcb zzcbVar, zzcb zzcbVar2, zzcb zzcbVar3, zzcb zzcbVar4) {
        this.zza = zzcbVar;
        this.zzb = zzcbVar2;
        this.zzc = zzcbVar3;
        this.zzd = zzcbVar4;
    }

    @Override
    public final Object zza() {
        return new zzaa((zzbc) this.zza.zza(), (zzx) this.zzb.zza(), (zzs) this.zzc.zza(), (zzbe) this.zzd.zza());
    }
}
