package com.google.android.gms.internal.measurement;

import android.util.Log;
public abstract class zzaag extends zzzf {
    private final String zza;

    protected zzaag(String str) {
        this.zza = str;
    }

    @Override
    public String zza() {
        return this.zza;
    }

    @Override
    public void zzd(RuntimeException runtimeException, zzzd zzzdVar) {
        Log.e("AbstractAndroidBackend", "Internal logging error", runtimeException);
    }
}
