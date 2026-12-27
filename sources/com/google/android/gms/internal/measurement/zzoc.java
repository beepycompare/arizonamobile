package com.google.android.gms.internal.measurement;

import java.io.IOException;
class zzoc extends zzof {
    private volatile long zza;

    zzoc(String str, String str2, zzph zzphVar) {
        super("com.google.android.gms.measurement", str2, zzphVar);
    }

    @Override
    protected final Object zzc(String str) throws IOException {
        return Long.valueOf(Long.parseLong(str));
    }

    @Override
    protected final Object zzd(Object obj) throws IOException {
        return (Long) obj;
    }

    @Override
    public final Object zze() {
        return Long.valueOf(this.zza);
    }

    @Override
    public final void zzh(Object obj) {
        this.zza = ((Long) obj).longValue();
    }
}
