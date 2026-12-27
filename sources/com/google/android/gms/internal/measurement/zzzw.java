package com.google.android.gms.internal.measurement;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Objects;
final class zzzw extends AbstractSet {
    final zzzy zza;

    zzzw(zzzy zzzyVar) {
        Objects.requireNonNull(zzzyVar);
        this.zza = zzzyVar;
    }

    @Override
    public final Iterator iterator() {
        return new zzzv(this);
    }

    @Override
    public final int size() {
        return this.zza.zzg();
    }
}
