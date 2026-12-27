package com.google.android.gms.internal.measurement;

import androidx.collection.SieveCacheKt;
import java.util.concurrent.atomic.AtomicLong;
final class zzxk extends zzyq {
    private static final zzyf zza = new zzxj();
    private final AtomicLong zzb = new AtomicLong(SieveCacheKt.NodeLinkMask);

    zzxk() {
    }

    static zzyq zza(zzzj zzzjVar, zzyd zzydVar) {
        Integer num = (Integer) zzzjVar.zzd(zzxx.zzb);
        if (num == null) {
            return null;
        }
        zzxk zzxkVar = (zzxk) zza.zzb(zzydVar, zzzjVar);
        return zzxkVar.zzb.incrementAndGet() >= ((long) num.intValue()) ? zzxkVar : zzc;
    }

    @Override
    public final void zzb() {
        this.zzb.set(0L);
    }
}
