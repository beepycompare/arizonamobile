package com.google.android.gms.internal.measurement;

import com.google.common.base.Preconditions;
import java.util.UUID;
abstract class zzvt extends zzvn {
    private final zzwl zza;

    zzvt(String str, zzws zzwsVar, zzwl zzwlVar, zzwq zzwqVar) {
        super(str, zzwsVar, zzwqVar);
        Preconditions.checkArgument(zzwlVar.zze());
        this.zza = zzwlVar;
    }

    @Override
    public final zzwl zzh() {
        return zzwl.zza(this.zza, zzl());
    }

    zzvt(String str, UUID uuid, String str2, zzwl zzwlVar, zzwq zzwqVar) {
        super(str, uuid, str2, zzwqVar);
        Preconditions.checkArgument(zzwlVar.zze());
        this.zza = zzwlVar;
    }
}
