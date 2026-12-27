package com.google.android.gms.internal.measurement;

import java.io.IOException;
class zzoa extends zzof {
    private volatile double zza;

    zzoa(String str, String str2, zzph zzphVar) {
        super("com.google.android.gms.measurement", "measurement.test.double_flag", zzphVar);
    }

    @Override
    protected final Object zzc(String str) throws IOException {
        return Double.valueOf(Double.parseDouble(str));
    }

    @Override
    protected final Object zzd(Object obj) throws IOException {
        return (Double) obj;
    }

    @Override
    public final Object zze() {
        return Double.valueOf(this.zza);
    }

    @Override
    public final void zzh(Object obj) {
        this.zza = ((Double) obj).doubleValue();
    }
}
