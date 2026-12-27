package com.google.android.gms.internal.measurement;

import java.io.IOException;
class zzny extends zzof {
    private volatile boolean zza;

    zzny(String str, String str2, zzph zzphVar) {
        super("com.google.android.gms.measurement", str2, zzphVar);
    }

    @Override
    protected final Object zzc(String str) throws IOException {
        return Boolean.valueOf(Boolean.parseBoolean(str));
    }

    @Override
    protected final Object zzd(Object obj) throws IOException {
        return (Boolean) obj;
    }

    @Override
    public final Object zze() {
        return Boolean.valueOf(this.zza);
    }

    @Override
    public final void zzh(Object obj) {
        this.zza = ((Boolean) obj).booleanValue();
    }
}
