package com.google.android.play.core.splitinstall.testing;

import com.google.android.play.core.splitinstall.internal.zzbz;
import com.google.android.play.core.splitinstall.internal.zzcb;
import com.google.android.play.core.splitinstall.zzad;
import java.io.File;
public final class zzt implements zzcb {
    private final zzcb zza;
    private final zzcb zzb;
    private final zzcb zzc;
    private final zzcb zzd;

    public zzt(zzcb zzcbVar, zzcb zzcbVar2, zzcb zzcbVar3, zzcb zzcbVar4) {
        this.zza = zzcbVar;
        this.zzb = zzcbVar2;
        this.zzc = zzcbVar3;
        this.zzd = zzcbVar4;
    }

    @Override
    public final Object zza() {
        return new FakeSplitInstallManager(((zzad) this.zza).zzb(), (File) this.zzb.zza(), (com.google.android.play.core.splitinstall.zzs) this.zzc.zza(), zzbz.zzb(this.zzd));
    }
}
