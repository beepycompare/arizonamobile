package com.google.android.gms.measurement;

import android.os.Bundle;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzic;
import com.google.android.gms.measurement.internal.zzjp;
import com.google.android.gms.measurement.internal.zzjq;
import com.google.android.gms.measurement.internal.zzlj;
import com.google.android.gms.measurement.internal.zzpl;
import java.util.List;
import java.util.Map;
final class zza extends zzc {
    private final zzic zza;
    private final zzlj zzb;

    public zza(zzic zzicVar) {
        super(null);
        Preconditions.checkNotNull(zzicVar);
        this.zza = zzicVar;
        this.zzb = zzicVar.zzj();
    }

    @Override
    public final void zza(String str, String str2, Bundle bundle) {
        this.zzb.zzA(str, str2, bundle);
    }

    @Override
    public final void zzb(String str, String str2, Bundle bundle, long j, long j2) {
        this.zzb.zzB(str, str2, bundle, true, false, j, 0L);
    }

    @Override
    public final Map zzc(boolean z) {
        List<zzpl> zzN = this.zzb.zzN(z);
        ArrayMap arrayMap = new ArrayMap(zzN.size());
        for (zzpl zzplVar : zzN) {
            Object zza = zzplVar.zza();
            if (zza != null) {
                arrayMap.put(zzplVar.zzb, zza);
            }
        }
        return arrayMap;
    }

    @Override
    public final Map zzd(String str, String str2, boolean z) {
        return this.zzb.zzO(str, str2, z);
    }

    @Override
    public final void zze(zzjp zzjpVar) {
        this.zzb.zzU(zzjpVar);
    }

    @Override
    public final void zzf(zzjq zzjqVar) {
        this.zzb.zzV(zzjqVar);
    }

    @Override
    public final void zzg(zzjq zzjqVar) {
        this.zzb.zzW(zzjqVar);
    }

    @Override
    public final String zzh() {
        return this.zzb.zzac();
    }

    @Override
    public final String zzi() {
        return this.zzb.zzad();
    }

    @Override
    public final String zzj() {
        return this.zzb.zzP();
    }

    @Override
    public final String zzk() {
        return this.zzb.zzae();
    }

    @Override
    public final long zzl() {
        return this.zza.zzk().zzd();
    }

    @Override
    public final void zzm(String str) {
        zzic zzicVar = this.zza;
        zzicVar.zzw().zza(str, zzicVar.zzba().elapsedRealtime());
    }

    @Override
    public final void zzn(String str) {
        zzic zzicVar = this.zza;
        zzicVar.zzw().zzb(str, zzicVar.zzba().elapsedRealtime());
    }

    @Override
    public final void zzo(Bundle bundle) {
        this.zzb.zzY(bundle);
    }

    @Override
    public final void zzp(String str, String str2, Bundle bundle) {
        this.zza.zzj().zzaa(str, str2, bundle);
    }

    @Override
    public final List zzq(String str, String str2) {
        return this.zzb.zzab(str, str2);
    }

    @Override
    public final int zzr(String str) {
        this.zzb.zzX(str);
        return 25;
    }

    @Override
    public final Boolean zzs() {
        return this.zzb.zzi();
    }

    @Override
    public final Integer zzt() {
        return this.zzb.zzl();
    }

    @Override
    public final String zzu() {
        return this.zzb.zzj();
    }

    @Override
    public final Long zzv() {
        return this.zzb.zzk();
    }

    @Override
    public final Double zzw() {
        return this.zzb.zzm();
    }

    @Override
    public final Object zzx(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    zzlj zzljVar = this.zzb;
                    if (i == 3) {
                        return zzljVar.zzl();
                    }
                    return zzljVar.zzi();
                }
                return this.zzb.zzm();
            }
            return this.zzb.zzk();
        }
        return this.zzb.zzj();
    }
}
