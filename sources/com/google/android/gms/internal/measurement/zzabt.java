package com.google.android.gms.internal.measurement;

import java.io.Closeable;
public final class zzabt implements Closeable {
    private static final ThreadLocal zza = new zzabs();
    private int zzb = 0;

    public static int zza() {
        return zzd().zzb;
    }

    public static zzabt zzc() {
        zzabt zzd = zzd();
        int i = zzd.zzb + 1;
        zzd.zzb = i;
        if (i != 0) {
            return zzd;
        }
        throw new AssertionError("Overflow of RecursionDepth (possible error in core library)");
    }

    private static zzabt zzd() {
        return (zzabt) zza.get();
    }

    @Override
    public final void close() {
        int i = this.zzb;
        if (i <= 0) {
            throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
        }
        this.zzb = i - 1;
    }

    public final int zzb() {
        return this.zzb;
    }
}
