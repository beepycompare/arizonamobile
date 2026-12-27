package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
final class zzaft implements Iterator {
    final zzafv zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    zzaft(zzafv zzafvVar, byte[] bArr) {
        Objects.requireNonNull(zzafvVar);
        this.zza = zzafvVar;
        this.zzb = -1;
    }

    private final Iterator zza() {
        if (this.zzd == null) {
            this.zzd = this.zza.zzk().entrySet().iterator();
        }
        return this.zzd;
    }

    @Override
    public final boolean hasNext() {
        int i = this.zzb + 1;
        zzafv zzafvVar = this.zza;
        if (i >= zzafvVar.zzj()) {
            return !zzafvVar.zzk().isEmpty() && zza().hasNext();
        }
        return true;
    }

    @Override
    public final Object next() {
        this.zzc = true;
        int i = this.zzb + 1;
        this.zzb = i;
        zzafv zzafvVar = this.zza;
        return i < zzafvVar.zzj() ? (zzafs) zzafvVar.zzi()[i] : (Map.Entry) zza().next();
    }

    @Override
    public final void remove() {
        if (!this.zzc) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzc = false;
        zzafv zzafvVar = this.zza;
        zzafvVar.zzh();
        int i = this.zzb;
        if (i < zzafvVar.zzj()) {
            this.zzb = i - 1;
            zzafvVar.zzg(i);
            return;
        }
        zza().remove();
    }
}
