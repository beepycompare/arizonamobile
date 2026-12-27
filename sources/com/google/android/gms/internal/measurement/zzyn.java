package com.google.android.gms.internal.measurement;
final class zzyn extends zzyq {
    final zzyq zza;
    final zzyq zzb;

    zzyn(zzyq zzyqVar, zzyq zzyqVar2) {
        this.zza = zzyqVar;
        this.zzb = zzyqVar2;
    }

    @Override
    public final void zzb() {
        try {
            this.zza.zzb();
        } finally {
            this.zzb.zzb();
        }
    }
}
