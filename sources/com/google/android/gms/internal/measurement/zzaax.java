package com.google.android.gms.internal.measurement;

import java.util.Comparator;
final class zzaax implements Comparator {
    zzaax() {
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        zzabd zza = zzabd.zza(obj);
        zzabd zza2 = zzabd.zza(obj2);
        if (zza == zza2) {
            int ordinal = zza.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            throw null;
                        }
                        return ((Double) obj).compareTo((Double) obj2);
                    }
                    return ((Long) obj).compareTo((Long) obj2);
                }
                return ((String) obj).compareTo((String) obj2);
            }
            return ((Boolean) obj).compareTo((Boolean) obj2);
        }
        return zza.compareTo(zza2);
    }
}
