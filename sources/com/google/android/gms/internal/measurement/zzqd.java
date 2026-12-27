package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Objects;
final class zzqd implements zzpm {
    final zzqe zza;
    private final zzqm zzb;

    zzqd(zzqe zzqeVar, zzqm zzqmVar) {
        Objects.requireNonNull(zzqeVar);
        this.zza = zzqeVar;
        this.zzb = zzqmVar;
    }

    @Override
    public final void zza(zzpl zzplVar) {
        Iterator it = this.zza.zzc().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((zzqc) it.next()).zza(zzplVar.zza()) && !z) {
                this.zzb.zza();
                z = true;
            }
        }
    }

    @Override
    public final void zzb(Throwable th) {
    }
}
