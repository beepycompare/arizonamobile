package com.google.android.gms.internal.measurement;
public final class zzajc implements zzajb {
    @Deprecated
    public static final zzom zza = zzagr.zzc().zza("measurement.integration.disable_firebase_instance_id", false);

    @Override
    public final boolean zza() {
        return true;
    }

    @Override
    public final boolean zzb() {
        return ((Boolean) zza.get()).booleanValue();
    }
}
