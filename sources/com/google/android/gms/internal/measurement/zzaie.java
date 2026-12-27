package com.google.android.gms.internal.measurement;
public final class zzaie implements zzaid {
    private static final zzpo zza = new zzpo(zzagr.zzc(), 6);

    @Override
    public final boolean zza() {
        return ((Boolean) zza.zza(0, "measurement.test.boolean_flag", false).get()).booleanValue();
    }

    @Override
    public final long zzb() {
        return ((Long) zza.zzb(1, "measurement.test.cached_long_flag", -1L).get()).longValue();
    }

    @Override
    public final double zzc() {
        return ((Double) zza.zzc(2, "measurement.test.double_flag", -3.0d).get()).doubleValue();
    }

    @Override
    public final long zzd() {
        return ((Long) zza.zzb(3, "measurement.test.int_flag", -2L).get()).longValue();
    }

    @Override
    public final long zze() {
        return ((Long) zza.zzb(4, "measurement.test.long_flag", -1L).get()).longValue();
    }

    @Override
    public final String zzf() {
        return (String) zza.zzd(5, "measurement.test.string_flag", "---").get();
    }
}
