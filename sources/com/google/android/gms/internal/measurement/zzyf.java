package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
public abstract class zzyf {
    private final ConcurrentHashMap zza = new ConcurrentHashMap();

    protected zzyf() {
    }

    protected abstract Object zza();

    public final Object zzb(zzyd zzydVar, zzzj zzzjVar) {
        ConcurrentHashMap concurrentHashMap = this.zza;
        Object obj = concurrentHashMap.get(zzydVar);
        if (obj != null) {
            return obj;
        }
        Object zza = zza();
        Object putIfAbsent = concurrentHashMap.putIfAbsent(zzydVar, zza);
        if (putIfAbsent == null) {
            int zza2 = zzzjVar.zza();
            zzye zzyeVar = null;
            for (int i = 0; i < zza2; i++) {
                if (zzxx.zzf.equals(zzzjVar.zzb(i))) {
                    Object zzc = zzzjVar.zzc(i);
                    if (zzc instanceof zzyj) {
                        if (zzyeVar == null) {
                            zzyeVar = new zzye(this, zzydVar);
                        }
                        ((zzyj) zzc).zza();
                    }
                }
            }
            return zza;
        }
        return putIfAbsent;
    }

    final ConcurrentHashMap zzc() {
        return this.zza;
    }
}
