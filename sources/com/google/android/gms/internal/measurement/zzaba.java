package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
final class zzaba implements Iterator {
    final zzabb zza;
    private int zzb;

    zzaba(zzabb zzabbVar) {
        Objects.requireNonNull(zzabbVar);
        this.zza = zzabbVar;
        this.zzb = 0;
    }

    @Override
    public final boolean hasNext() {
        int i = this.zzb;
        zzabb zzabbVar = this.zza;
        return i < zzabbVar.zzc() - zzabbVar.zzb();
    }

    @Override
    public final Object next() {
        int i = this.zzb;
        zzabb zzabbVar = this.zza;
        if (i < zzabbVar.zzc() - zzabbVar.zzb()) {
            zzabc zzabcVar = zzabbVar.zzb;
            Object obj = zzabcVar.zzb()[zzabbVar.zzb() + i];
            this.zzb = i + 1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
