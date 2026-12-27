package com.google.android.gms.internal.measurement;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
final class zzabb extends AbstractSet {
    final int zza;
    final zzabc zzb;

    zzabb(zzabc zzabcVar, int i) {
        Objects.requireNonNull(zzabcVar);
        this.zzb = zzabcVar;
        this.zza = i;
    }

    @Override
    public final boolean contains(Object obj) {
        return Arrays.binarySearch(this.zzb.zzb(), zzb(), zzc(), obj, this.zza == -1 ? zzabc.zza : zzabe.zzb) >= 0;
    }

    @Override
    public final Iterator iterator() {
        return new zzaba(this);
    }

    @Override
    public final int size() {
        return zzc() - zzb();
    }

    final Object zza(int i) {
        return this.zzb.zzb()[zzb() + i];
    }

    final int zzb() {
        int i = this.zza;
        if (i == -1) {
            return 0;
        }
        return this.zzb.zzc()[i];
    }

    final int zzc() {
        return this.zzb.zzc()[this.zza + 1];
    }
}
