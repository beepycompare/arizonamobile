package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;
final class zzwn {
    int zza;
    final int zzb;
    zzwn zzc;
    final Map zzd = new HashMap(0);

    zzwn(int i, int i2, zzwn zzwnVar) {
        if (i <= i2) {
            this.zza = i;
            this.zzb = i2;
            this.zzc = null;
            return;
        }
        throw new IllegalArgumentException();
    }

    public final String toString() {
        int identityHashCode = System.identityHashCode(this);
        StringBuilder sb = new StringBuilder(String.valueOf(identityHashCode).length() + 4);
        sb.append("Node");
        sb.append(identityHashCode);
        return sb.toString();
    }
}
