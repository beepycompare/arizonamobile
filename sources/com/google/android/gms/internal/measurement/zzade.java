package com.google.android.gms.internal.measurement;
final class zzade {
    private final Object zza;
    private final int zzb;

    zzade(Object obj, int i) {
        this.zza = obj;
        this.zzb = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzade) {
            zzade zzadeVar = (zzade) obj;
            return this.zza == zzadeVar.zza && this.zzb == zzadeVar.zzb;
        }
        return false;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
