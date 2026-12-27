package com.google.android.gms.internal.measurement;
public final class zzahv implements zzahu {
    @Deprecated
    public static final zzom zza;
    @Deprecated
    public static final zzom zzb;

    static {
        zzog zzc = zzagr.zzc();
        zza = zzc.zza("45753512", false);
        zzb = zzc.zza("measurement.gbraid_campaign.stop_lgclid", false);
    }

    @Override
    public final boolean zza() {
        return ((Boolean) zza.get()).booleanValue();
    }

    @Override
    public final boolean zzb() {
        return ((Boolean) zzb.get()).booleanValue();
    }
}
