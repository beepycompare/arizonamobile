package com.google.android.gms.internal.measurement;

import java.util.UUID;
public final class zzwg extends zzvt {
    public static final zzwg zza = new zzwg(UUID.randomUUID());

    private zzwg(UUID uuid) {
        super("<skip trace>", uuid, zzvn.zzcL(uuid), zzwk.zza, zzvy.zzd());
    }

    @Override
    public final zzws zzj(String str, String str2, String str3, int i, zzwl zzwlVar, zzwq zzwqVar) {
        throw new IllegalStateException("Can't create child trace for no trace!");
    }

    @Override
    public final long zzk() {
        return -1L;
    }

    @Override
    public final zzwl zzl() {
        return zzwk.zza;
    }
}
