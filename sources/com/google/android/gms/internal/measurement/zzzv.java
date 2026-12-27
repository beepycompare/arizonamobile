package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Objects;
final class zzzv implements Iterator {
    final zzzw zza;
    private int zzb;

    zzzv(zzzw zzzwVar) {
        Objects.requireNonNull(zzzwVar);
        this.zza = zzzwVar;
        this.zzb = 0;
    }

    @Override
    public final boolean hasNext() {
        return this.zzb < this.zza.zza.zzg();
    }

    @Override
    public final Object next() {
        int i = this.zzb;
        this.zzb = i + 1;
        zzzy zzzyVar = this.zza.zza;
        return zzzyVar.zzd(zzzyVar.zzf()[i] & 31);
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
