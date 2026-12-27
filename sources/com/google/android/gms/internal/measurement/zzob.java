package com.google.android.gms.internal.measurement;
final class zzob extends zzoc {
    private final long zza;

    zzob(String str, String str2, zzph zzphVar, long j) {
        super("com.google.android.gms.measurement", str2, zzphVar);
        this.zza = j;
    }

    @Override
    public final Object zza() {
        return Long.valueOf(this.zza);
    }
}
