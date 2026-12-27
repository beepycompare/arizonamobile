package com.google.android.gms.internal.measurement;

import java.util.Map;
final class zzaej implements Map.Entry {
    private final Map.Entry zza;

    @Override
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override
    public final Object getValue() {
        zzael zzaelVar = (zzael) this.zza.getValue();
        if (zzaelVar == null) {
            return null;
        }
        zzaelVar.zzd(null);
        return zzaelVar.zza;
    }

    @Override
    public final Object setValue(Object obj) {
        if (!(obj instanceof zzafc)) {
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
        return ((zzael) this.zza.getValue()).zza((zzafc) obj);
    }

    public final zzael zza() {
        return (zzael) this.zza.getValue();
    }
}
