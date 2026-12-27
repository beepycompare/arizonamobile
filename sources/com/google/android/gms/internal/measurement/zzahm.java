package com.google.android.gms.internal.measurement;
public final class zzahm implements zzahl {
    @Deprecated
    public static final zzom zza;
    @Deprecated
    public static final zzom zzb;

    static {
        zzog zzc = zzagr.zzc();
        zza = zzc.zza("measurement.service.store_null_safelist", true);
        zzb = zzc.zza("measurement.service.store_safelist", true);
    }

    @Override
    public final boolean zza() {
        return true;
    }

    @Override
    public final boolean zzb() {
        return ((Boolean) zza.get()).booleanValue();
    }

    @Override
    public final boolean zzc() {
        return ((Boolean) zzb.get()).booleanValue();
    }
}
