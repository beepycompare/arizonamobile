package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.util.List;
final class zzrr {
    private zzsx zza;
    private List zzb;
    private List zzc;
    private Uri zzd;
    private Uri zze;

    private zzrr() {
        throw null;
    }

    zzrr(byte[] bArr) {
    }

    final zzrr zza(zzsx zzsxVar) {
        this.zza = zzsxVar;
        return this;
    }

    final zzrr zzb(List list) {
        this.zzb = list;
        return this;
    }

    final zzrr zzc(List list) {
        this.zzc = list;
        return this;
    }

    final zzrr zzd(Uri uri) {
        this.zze = uri;
        return this;
    }

    final zzrr zze(Uri uri) {
        this.zzd = uri;
        return this;
    }

    final zzsx zzf() {
        return this.zza;
    }

    final List zzg() {
        return this.zzb;
    }

    final List zzh() {
        return this.zzc;
    }

    final Uri zzi() {
        return this.zzd;
    }

    final Uri zzj() {
        return this.zze;
    }
}
