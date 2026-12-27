package com.google.android.gms.internal.measurement;

import java.util.Objects;
import java.util.logging.Level;
final class zzxq extends zzxo implements zzxp {
    final zzxs zza;

    zzxq(zzxs zzxsVar, Level level, boolean z) {
        super(level, false);
        Objects.requireNonNull(zzxsVar);
        this.zza = zzxsVar;
    }

    @Override
    protected final zzxi zzc() {
        return this.zza;
    }

    @Override
    protected final zzyi zzd() {
        return this;
    }
}
