package com.google.android.gms.internal.measurement;
final class zzzi extends zzzj {
    static final zzzi zza = new zzzi();

    private zzzi() {
    }

    @Override
    public final int zza() {
        return 0;
    }

    @Override
    public final zzyl zzb(int i) {
        throw new IndexOutOfBoundsException("cannot read from empty metadata");
    }

    @Override
    public final Object zzc(int i) {
        throw new IndexOutOfBoundsException("cannot read from empty metadata");
    }

    @Override
    public final Object zzd(zzyl zzylVar) {
        return null;
    }
}
