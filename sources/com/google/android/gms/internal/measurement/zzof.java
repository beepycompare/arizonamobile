package com.google.android.gms.internal.measurement;
abstract class zzof extends zznp implements zznw {
    private volatile int zza;
    private zzps zzb;

    zzof(String str, String str2, zzph zzphVar) {
        super("com.google.android.gms.measurement", str2, zzphVar);
        this.zza = -1;
    }

    @Override
    protected final Object zzb(zzlk zzlkVar) {
        return zzaA(this, zzlkVar, "");
    }

    @Override
    public final int zzf() {
        return this.zza;
    }

    @Override
    public final zzps zzg() {
        return this.zzb;
    }

    @Override
    public final void zzi(int i) {
        this.zza = i;
    }

    @Override
    public final void zzj(zzps zzpsVar) {
        this.zzb = zzpsVar;
    }
}
