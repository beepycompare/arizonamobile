package com.google.android.gms.internal.measurement;

import java.util.List;
public final class zzbb extends zzav {
    protected zzbb() {
        this.zza.add(zzbk.AND);
        this.zza.add(zzbk.NOT);
        this.zza.add(zzbk.OR);
    }

    @Override
    public final zzao zza(String str, zzg zzgVar, List list) {
        zzbk zzbkVar = zzbk.ADD;
        int ordinal = zzh.zze(str).ordinal();
        if (ordinal == 1) {
            zzh.zza(zzbk.AND.name(), 2, list);
            zzao zza = zzgVar.zza((zzao) list.get(0));
            return zza.zze().booleanValue() ? zzgVar.zza((zzao) list.get(1)) : zza;
        } else if (ordinal == 47) {
            zzh.zza(zzbk.NOT.name(), 1, list);
            return new zzaf(Boolean.valueOf(!zzgVar.zza((zzao) list.get(0)).zze().booleanValue()));
        } else if (ordinal == 50) {
            zzh.zza(zzbk.OR.name(), 2, list);
            zzao zza2 = zzgVar.zza((zzao) list.get(0));
            return !zza2.zze().booleanValue() ? zzgVar.zza((zzao) list.get(1)) : zza2;
        } else {
            return super.zzb(str);
        }
    }
}
