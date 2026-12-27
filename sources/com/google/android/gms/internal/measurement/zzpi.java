package com.google.android.gms.internal.measurement;

import com.google.common.base.Preconditions;
final class zzpi implements zzph {
    private volatile zzon zza;
    private zzpg zzb;

    zzpi(zzon zzonVar, byte[] bArr) {
        this.zza = zzonVar;
    }

    @Override
    public final zzpg zza(zzlk zzlkVar, String str) {
        Preconditions.checkArgument(true);
        zzon zzonVar = this.zza;
        zzon zzonVar2 = zzpg.zza;
        if (zzonVar != zzonVar2) {
            this.zzb = zzpg.zzd().zzc(zzlkVar, zzonVar, "").zza(zzlkVar, "");
            this.zza = zzonVar2;
        }
        return this.zzb;
    }
}
