package com.google.android.gms.internal.measurement;
public final class zzain implements zzaim {
    @Deprecated
    public static final zzom zza;
    @Deprecated
    public static final zzom zzb;

    static {
        zzog zzc = zzagr.zzc();
        zza = zzc.zza("measurement.experiment.enable_passthrough_experiment_reporting", true);
        zzb = zzc.zza("measurement.experiment.enable_phenotype_experiment_reporting", true);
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
