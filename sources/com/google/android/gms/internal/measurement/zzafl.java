package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
final class zzafl {
    private static final zzafl zza = new zzafl();
    private final ConcurrentHashMap zzc = new ConcurrentHashMap();
    private final zzaet zzb = new zzaet();

    private zzafl() {
    }

    static zzafl zza() {
        return zza;
    }

    private <T> zzafp<T> zzc(Class<T> cls) {
        ConcurrentHashMap concurrentHashMap = this.zzc;
        zzafp<T> zza2 = this.zzb.zza(cls);
        zzafp<T> zzafpVar = (zzafp) concurrentHashMap.putIfAbsent(cls, zza2);
        return zzafpVar != null ? zzafpVar : zza2;
    }

    final zzafp zzb(Class cls) {
        Object obj = this.zzc.get(cls);
        if (obj == null) {
            return zzc(cls);
        }
        return (zzafp) obj;
    }
}
