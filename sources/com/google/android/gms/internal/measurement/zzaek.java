package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
final class zzaek implements Iterator {
    private final Iterator zza;

    public zzaek(Iterator it) {
        this.zza = it;
    }

    @Override
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.zza.next();
        return entry.getValue() instanceof zzael ? new zzaej(entry, null) : entry;
    }

    @Override
    public final void remove() {
        this.zza.remove();
    }
}
