package com.google.android.gms.internal.measurement;
public final class zzaha implements zzagz {
    @Deprecated
    public static final zzom zza;
    @Deprecated
    public static final zzom zzb;

    static {
        zzog zzc = zzagr.zzc();
        zza = zzc.zza("measurement.set_default_event_parameters.fix_app_update_logging", true);
        zzb = zzc.zza("measurement.set_default_event_parameters.fix_service_request_ordering", false);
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
