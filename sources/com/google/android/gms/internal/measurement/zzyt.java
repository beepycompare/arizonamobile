package com.google.android.gms.internal.measurement;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
final class zzyt extends zzyq {
    private static final zzyf zzb = new zzyr();
    private static final ThreadLocal zze = new zzys();
    final AtomicInteger zza = new AtomicInteger();

    zzyt() {
    }

    static zzyq zza(zzzj zzzjVar, zzyd zzydVar) {
        int i;
        Integer num = (Integer) zzzjVar.zzd(zzxx.zzc);
        if (num == null || num.intValue() <= 0) {
            return null;
        }
        zzyt zzytVar = (zzyt) zzb.zzb(zzydVar, zzzjVar);
        if (((Random) zze.get()).nextInt(num.intValue()) == 0) {
            i = zzytVar.zza.incrementAndGet();
        } else {
            i = zzytVar.zza.get();
        }
        return i > 0 ? zzytVar : zzc;
    }

    @Override
    public final void zzb() {
        this.zza.decrementAndGet();
    }
}
