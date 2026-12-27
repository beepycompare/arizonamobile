package com.google.android.gms.internal.measurement;

import com.google.common.base.Function;
final class zzqz implements Function {
    static final zzqz zza = new zzqz();

    private zzqz() {
    }

    @Override
    public final Object apply(Object obj) {
        zzmk zzmkVar = (zzmk) obj;
        if (zzmkVar.zza() == 29514) {
            zznn zzd = zzno.zzd();
            zznh zzo = zzni.zzo();
            zzo.zza(System.currentTimeMillis());
            zzd.zza(zzo);
            return (zzno) zzd.zzbd();
        }
        throw zzmkVar;
    }
}
