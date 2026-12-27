package com.google.android.gms.tasks;

import java.util.Objects;
final class zza implements OnSuccessListener {
    final OnTokenCanceledListener zza;

    zza(zzb zzbVar, OnTokenCanceledListener onTokenCanceledListener) {
        this.zza = onTokenCanceledListener;
        Objects.requireNonNull(zzbVar);
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r1 = (Void) obj;
        this.zza.onCanceled();
    }
}
