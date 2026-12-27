package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Objects;
final class zzm extends zzai {
    final zzo zza;

    zzm(zzn zznVar, String str, zzo zzoVar) {
        super("getValue");
        this.zza = zzoVar;
        Objects.requireNonNull(zznVar);
    }

    @Override
    public final zzao zza(zzg zzgVar, List list) {
        zzh.zza("getValue", 2, list);
        zzao zza = zzgVar.zza((zzao) list.get(0));
        zzao zza2 = zzgVar.zza((zzao) list.get(1));
        String zza3 = this.zza.zza(zza.zzc());
        return zza3 != null ? new zzas(zza3) : zza2;
    }
}
