package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
final class zzad implements Iterator {
    final zzae zza;
    private int zzb;

    zzad(zzae zzaeVar) {
        Objects.requireNonNull(zzaeVar);
        this.zza = zzaeVar;
        this.zzb = 0;
    }

    @Override
    public final boolean hasNext() {
        return this.zzb < this.zza.zzh();
    }

    @Override
    public final Object next() {
        zzae zzaeVar = this.zza;
        int i = this.zzb;
        int zzh = zzaeVar.zzh();
        int i2 = this.zzb;
        if (i < zzh) {
            this.zzb = i2 + 1;
            return zzaeVar.zzl(i2);
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 21);
        sb.append("Out of bounds index: ");
        sb.append(i2);
        throw new NoSuchElementException(sb.toString());
    }
}
