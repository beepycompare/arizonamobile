package com.google.android.gms.internal.common;
abstract class zzv extends zzk {
    final CharSequence zzb;
    final zzp zzc;
    final boolean zzd;
    int zze = 0;
    int zzf = Integer.MAX_VALUE;

    zzv(zzw zzwVar, CharSequence charSequence) {
        this.zzc = zzwVar.zzf();
        this.zzd = zzwVar.zzg();
        this.zzb = charSequence;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final java.lang.Object zza() {
        /*
            r5 = this;
            int r0 = r5.zze
        L2:
            int r1 = r5.zze
            r2 = -1
            if (r1 == r2) goto L6b
            int r1 = r5.zzc(r1)
            if (r1 != r2) goto L17
            java.lang.CharSequence r1 = r5.zzb
            int r1 = r1.length()
            r5.zze = r2
            r3 = r2
            goto L1d
        L17:
            int r3 = r5.zzd(r1)
            r5.zze = r3
        L1d:
            if (r3 != r0) goto L2e
            int r3 = r3 + 1
            r5.zze = r3
            java.lang.CharSequence r1 = r5.zzb
            int r1 = r1.length()
            if (r3 <= r1) goto L2
            r5.zze = r2
            goto L2
        L2e:
            if (r0 >= r1) goto L35
            java.lang.CharSequence r3 = r5.zzb
            r3.charAt(r0)
        L35:
            if (r0 >= r1) goto L3e
            java.lang.CharSequence r3 = r5.zzb
            int r4 = r1 + (-1)
            r3.charAt(r4)
        L3e:
            boolean r3 = r5.zzd
            if (r3 == 0) goto L47
            if (r0 != r1) goto L47
            int r0 = r5.zze
            goto L2
        L47:
            int r3 = r5.zzf
            r4 = 1
            if (r3 != r4) goto L5d
            java.lang.CharSequence r1 = r5.zzb
            int r3 = r1.length()
            r5.zze = r2
            if (r3 <= r0) goto L5b
            int r2 = r3 + (-1)
            r1.charAt(r2)
        L5b:
            r1 = r3
            goto L60
        L5d:
            int r3 = r3 + r2
            r5.zzf = r3
        L60:
            java.lang.CharSequence r5 = r5.zzb
            java.lang.CharSequence r5 = r5.subSequence(r0, r1)
            java.lang.String r5 = r5.toString()
            return r5
        L6b:
            r5.zzb()
            r5 = 0
            r0 = r5
            java.lang.String r0 = (java.lang.String) r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.common.zzv.zza():java.lang.Object");
    }

    abstract int zzc(int i);

    abstract int zzd(int i);
}
