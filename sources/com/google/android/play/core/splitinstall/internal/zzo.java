package com.google.android.play.core.splitinstall.internal;
final class zzo extends zzp {
    private final int zza;
    private final long zzb;

    zzo(int i, long j) {
        this.zza = i;
        this.zzb = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzp) {
            zzp zzpVar = (zzp) obj;
            if (this.zza == zzpVar.zza() && this.zzb == zzpVar.zzb()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.zzb;
        return ((int) (j ^ (j >>> 32))) ^ ((this.zza ^ 1000003) * 1000003);
    }

    public final String toString() {
        int i = this.zza;
        long j = this.zzb;
        return "EventRecord{eventType=" + i + ", eventTimestamp=" + j + "}";
    }

    @Override
    public final int zza() {
        return this.zza;
    }

    @Override
    public final long zzb() {
        return this.zzb;
    }
}
