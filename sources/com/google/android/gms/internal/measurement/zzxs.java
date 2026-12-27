package com.google.android.gms.internal.measurement;

import java.util.logging.Level;
import javax.annotation.Nonnull;
public final class zzxs extends zzxi {
    private static final zzxr zza = new zzxr(null);

    zzxs(zzzf zzzfVar) {
        super(zzzfVar);
    }

    @Nonnull
    @Deprecated
    public static zzxs zzd(String str) {
        return new zzxs(zzaad.zzd("Phlogger"));
    }

    public final zzxp zze(Level level) {
        boolean zzb = zzb(level);
        zzaad.zzh(zza(), level, zzb);
        return !zzb ? zza : new zzxq(this, level, false);
    }
}
