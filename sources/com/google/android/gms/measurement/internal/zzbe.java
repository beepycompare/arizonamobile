package com.google.android.gms.measurement.internal;

import java.util.Iterator;
import java.util.Objects;
final class zzbe implements Iterator {
    final Iterator zza;
    final zzbf zzb;

    zzbe(zzbf zzbfVar) {
        Objects.requireNonNull(zzbfVar);
        this.zzb = zzbfVar;
        this.zza = zzbfVar.zzg().keySet().iterator();
    }

    @Override
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }

    @Override
    public final String next() {
        return (String) this.zza.next();
    }
}
