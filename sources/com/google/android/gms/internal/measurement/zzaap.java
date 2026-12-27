package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
final class zzaap extends zzaat {
    private static final zzaap zza = new zzaap(zzaat.zze());
    private final AtomicReference zzb;

    zzaap(zzaat zzaatVar) {
        this.zzb = new AtomicReference(zzaatVar);
    }

    public static final zzaap zza() {
        return zza;
    }

    @Override
    public final boolean zzb(String str, Level level, boolean z) {
        ((zzaat) this.zzb.get()).zzb(str, level, z);
        return false;
    }

    @Override
    public final zzabe zzc() {
        return ((zzaat) this.zzb.get()).zzc();
    }

    @Override
    public final zzzj zzd() {
        return ((zzaat) this.zzb.get()).zzd();
    }
}
