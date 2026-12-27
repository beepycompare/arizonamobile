package com.google.android.play.core.splitcompat;

import java.io.File;
import java.io.IOException;
final class zzg implements zzl {
    final zzh zza;

    zzg(zzh zzhVar) {
        this.zza = zzhVar;
    }

    @Override
    public final void zza(zzm zzmVar, File file, boolean z) throws IOException {
        this.zza.zzb.add(file);
        if (z) {
            return;
        }
        this.zza.zzc.set(false);
    }
}
