package com.google.android.gms.internal.measurement;

import android.content.Context;
public final class zzrw {
    private final Context zza;
    private final zzsh zzb = new zzsh();

    zzrw(Context context, byte[] bArr) {
        zzsq.zza(context != null, "Context cannot be null", new Object[0]);
        this.zza = context.getApplicationContext();
    }

    public final zzrx zza() {
        return new zzrx(this, null);
    }

    final Context zzb() {
        return this.zza;
    }

    final zzsh zzc() {
        return this.zzb;
    }
}
