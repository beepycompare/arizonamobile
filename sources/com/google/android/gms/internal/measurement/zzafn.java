package com.google.android.gms.internal.measurement;
final class zzafn implements zzaez {
    private final zzafc zza;
    private final String zzb;
    private final Object[] zzc;
    private final int zzd;

    zzafn(zzafc zzafcVar, String str, Object[] objArr) {
        this.zza = zzafcVar;
        this.zzb = str;
        this.zzc = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.zzd = charAt;
            return;
        }
        int i = charAt & 8191;
        int i2 = 1;
        int i3 = 13;
        while (true) {
            int i4 = i2 + 1;
            char charAt2 = str.charAt(i2);
            if (charAt2 < 55296) {
                this.zzd = i | (charAt2 << i3);
                return;
            }
            i |= (charAt2 & 8191) << i3;
            i3 += 13;
            i2 = i4;
        }
    }

    @Override
    public final boolean zza() {
        return (this.zzd & 2) == 2;
    }

    @Override
    public final zzafc zzb() {
        return this.zza;
    }

    @Override
    public final int zzc() {
        int i = this.zzd;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }

    final String zzd() {
        return this.zzb;
    }

    final Object[] zze() {
        return this.zzc;
    }
}
