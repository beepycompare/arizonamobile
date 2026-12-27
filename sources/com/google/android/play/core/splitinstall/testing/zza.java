package com.google.android.play.core.splitinstall.testing;

import java.util.Map;
final class zza extends zzu {
    private Integer zza;
    private Map zzb;

    zza() {
    }

    @Override
    final zzu zza(int i) {
        this.zza = Integer.valueOf(i);
        return this;
    }

    @Override
    final zzu zzb(Map map) {
        if (map != null) {
            this.zzb = map;
            return this;
        }
        throw new NullPointerException("Null splitInstallErrorCodeByModule");
    }

    @Override
    final zzv zzc() {
        if (this.zzb == null) {
            throw new IllegalStateException("Missing required properties: splitInstallErrorCodeByModule");
        }
        return new zzc(this.zza, this.zzb, null);
    }

    @Override
    final Map zzd() {
        Map map = this.zzb;
        if (map != null) {
            return map;
        }
        throw new IllegalStateException("Property \"splitInstallErrorCodeByModule\" has not been set");
    }
}
