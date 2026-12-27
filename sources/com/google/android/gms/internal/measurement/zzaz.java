package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;
final class zzaz implements Comparator {
    final zzai zza;
    final zzg zzb;

    zzaz(zzai zzaiVar, zzg zzgVar) {
        this.zza = zzaiVar;
        this.zzb = zzgVar;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        zzao zzaoVar = (zzao) obj;
        zzao zzaoVar2 = (zzao) obj2;
        if (zzaoVar instanceof zzat) {
            return !(zzaoVar2 instanceof zzat) ? 1 : 0;
        } else if (zzaoVar2 instanceof zzat) {
            return -1;
        } else {
            zzai zzaiVar = this.zza;
            if (zzaiVar == null) {
                return zzaoVar.zzc().compareTo(zzaoVar2.zzc());
            }
            return (int) zzh.zzi(zzaiVar.zza(this.zzb, Arrays.asList(zzaoVar, zzaoVar2)).zzd().doubleValue());
        }
    }
}
