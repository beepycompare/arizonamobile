package com.google.android.gms.internal.measurement;

import java.io.IOException;
class zzoe extends zzof {
    private volatile String zza;

    zzoe(String str, String str2, zzph zzphVar) {
        super("com.google.android.gms.measurement", str2, zzphVar);
    }

    @Override
    protected final Object zzc(String str) throws IOException {
        return str;
    }

    @Override
    protected final Object zzd(Object obj) throws IOException {
        return (String) obj;
    }

    @Override
    public final Object zze() {
        return this.zza;
    }

    @Override
    public final void zzh(Object obj) {
        this.zza = (String) obj;
    }
}
