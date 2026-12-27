package com.google.android.gms.internal.measurement;

import com.google.common.base.Preconditions;
import java.io.IOException;
abstract class zznp implements zzom {
    private final String zza;
    private final zzph zzb;

    zznp(String str, String str2, zzph zzphVar) {
        this.zza = str2;
        this.zzb = zzphVar;
    }

    @Override
    public final Object get() {
        return Preconditions.checkNotNull(zzb(zzlk.zzb()));
    }

    protected Object zza() {
        return null;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final java.lang.Object zzaA(com.google.android.gms.internal.measurement.zznw r9, final com.google.android.gms.internal.measurement.zzlk r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zznp.zzaA(com.google.android.gms.internal.measurement.zznw, com.google.android.gms.internal.measurement.zzlk, java.lang.String):java.lang.Object");
    }

    protected abstract Object zzb(zzlk zzlkVar);

    protected abstract Object zzc(String str) throws IOException;

    protected abstract Object zzd(Object obj) throws IOException;
}
