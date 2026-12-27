package com.google.android.gms.internal.measurement;

import java.util.Set;
final class zzzy extends zzaaa {
    private final zzzj zza;
    private final zzzj zzb;
    private final int[] zzc;
    private final int zzd;

    zzzy(zzzj zzzjVar, zzzj zzzjVar2, byte[] bArr) {
        super(null);
        this.zza = zzzjVar;
        this.zzb = zzzjVar2;
        int zza = zzzjVar2.zza();
        zzabr.zzb(zza <= 28, "metadata size too large");
        int[] iArr = new int[zza];
        this.zzc = iArr;
        long j = 0;
        int i = 0;
        int i2 = 0;
        while (i < iArr.length) {
            zzyl zzd = zzd(i);
            long zzi = zzd.zzi() | j;
            if (zzi == j) {
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        i3 = -1;
                        break;
                    } else if (zzd.equals(zzd(iArr[i3] & 31))) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 != -1) {
                    iArr[i3] = zzd.zzf() ? iArr[i3] | (1 << (i + 4)) : i;
                    i++;
                    j = zzi;
                }
            }
            iArr[i2] = i;
            i2++;
            i++;
            j = zzi;
        }
        this.zzd = i2;
    }

    public final zzyl zzd(int i) {
        zzzj zzzjVar = this.zza;
        int zza = zzzjVar.zza();
        return i >= zza ? this.zzb.zzb(i - zza) : zzzjVar.zzb(i);
    }

    public final Object zze(int i) {
        zzzj zzzjVar = this.zza;
        int zza = zzzjVar.zza();
        return i >= zza ? this.zzb.zzc(i - zza) : zzzjVar.zzc(i);
    }

    @Override
    public final void zza(zzzq zzzqVar, Object obj) {
        for (int i = 0; i < this.zzd; i++) {
            int i2 = this.zzc[i];
            zzyl zzd = zzd(i2 & 31);
            if (!zzd.zzf()) {
                zzzqVar.zza(zzd, zzd.zze(zze(i2)), obj);
            } else {
                zzzqVar.zzb(zzd, new zzzx(this, zzd, i2, null), obj);
            }
        }
    }

    @Override
    public final int zzb() {
        return this.zzd;
    }

    @Override
    public final Set zzc() {
        return new zzzw(this);
    }

    final int[] zzf() {
        return this.zzc;
    }

    final int zzg() {
        return this.zzd;
    }
}
