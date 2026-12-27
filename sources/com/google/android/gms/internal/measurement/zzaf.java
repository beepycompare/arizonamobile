package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Iterator;
import java.util.List;
public final class zzaf implements zzao {
    private final boolean zza;

    public zzaf(Boolean bool) {
        this.zza = bool == null ? false : bool.booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzaf) && this.zza == ((zzaf) obj).zza;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.zza).hashCode();
    }

    public final String toString() {
        return String.valueOf(this.zza);
    }

    @Override
    public final String zzc() {
        return Boolean.toString(this.zza);
    }

    @Override
    public final Double zzd() {
        return Double.valueOf(true != this.zza ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : 1.0d);
    }

    @Override
    public final Boolean zze() {
        return Boolean.valueOf(this.zza);
    }

    @Override
    public final Iterator zzf() {
        return null;
    }

    @Override
    public final zzao zzt() {
        return new zzaf(Boolean.valueOf(this.zza));
    }

    @Override
    public final zzao zzcG(String str, zzg zzgVar, List list) {
        boolean equals = "toString".equals(str);
        boolean z = this.zza;
        if (equals) {
            return new zzas(Boolean.toString(z));
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", Boolean.toString(z), str));
    }
}
