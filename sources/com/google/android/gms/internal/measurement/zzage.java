package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;
final class zzage extends zzagf {
    zzage(Unsafe unsafe) {
        super(unsafe);
    }

    @Override
    public final void zza(Object obj, long j, byte b) {
        if (zzagg.zzb) {
            zzagg.zzC(obj, j, b);
        } else {
            zzagg.zzD(obj, j, b);
        }
    }

    @Override
    public final boolean zzb(Object obj, long j) {
        if (zzagg.zzb) {
            return zzagg.zzt(obj, j);
        }
        return zzagg.zzu(obj, j);
    }

    @Override
    public final void zzc(Object obj, long j, boolean z) {
        if (zzagg.zzb) {
            zzagg.zzC(obj, j, r3 ? (byte) 1 : (byte) 0);
        } else {
            zzagg.zzD(obj, j, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override
    public final float zzd(Object obj, long j) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j));
    }

    @Override
    public final void zze(Object obj, long j, float f) {
        this.zza.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override
    public final double zzf(Object obj, long j) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j));
    }

    @Override
    public final void zzg(Object obj, long j, double d) {
        this.zza.putLong(obj, j, Double.doubleToLongBits(d));
    }
}
