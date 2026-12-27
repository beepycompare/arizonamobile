package com.google.android.play.core.splitcompat;

import java.io.IOException;
import java.util.Set;
import java.util.zip.ZipFile;
final class zzi implements zzk {
    final Set zza;
    final zzt zzb;
    final zzn zzc;

    zzi(zzn zznVar, Set set, zzt zztVar) {
        this.zzc = zznVar;
        this.zza = set;
        this.zzb = zztVar;
    }

    @Override
    public final void zza(ZipFile zipFile, Set set) throws IOException {
        this.zza.addAll(zzn.zza(this.zzc, set, this.zzb, zipFile));
    }
}
