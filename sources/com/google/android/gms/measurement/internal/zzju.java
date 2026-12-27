package com.google.android.gms.measurement.internal;

import java.util.Objects;
final class zzju extends zzaz {
    final zzlj zza;

    zzju(zzlj zzljVar, zzjg zzjgVar) {
        super(zzjgVar);
        Objects.requireNonNull(zzljVar);
        this.zza = zzljVar;
    }

    @Override
    public final void zza() {
        final zzlj zzj = this.zza.zzu.zzj();
        Objects.requireNonNull(zzj);
        new Thread(new Runnable() {
            @Override
            public final void run() {
                zzlj.this.zzw();
            }
        }).start();
    }
}
