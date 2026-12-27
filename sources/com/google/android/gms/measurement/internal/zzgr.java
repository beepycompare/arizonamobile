package com.google.android.gms.measurement.internal;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Objects;
final class zzgr implements Runnable {
    final int zza;
    final String zzb;
    final Object zzc;
    final Object zzd;
    final Object zze;
    final zzgu zzf;

    zzgr(zzgu zzguVar, int i, String str, Object obj, Object obj2, Object obj3) {
        this.zza = i;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        this.zze = obj3;
        Objects.requireNonNull(zzguVar);
        this.zzf = zzguVar;
    }

    @Override
    public final void run() {
        zzgu zzguVar = this.zzf;
        zzhh zzd = zzguVar.zzu.zzd();
        if (zzd.zzv()) {
            if (zzguVar.zzr() == 0) {
                zzic zzicVar = zzguVar.zzu;
                if (zzicVar.zzc().zzj()) {
                    zzicVar.zzaV();
                    zzguVar.zzs('C');
                } else {
                    zzicVar.zzaV();
                    zzguVar.zzs('c');
                }
            }
            if (zzguVar.zzt() < 0) {
                zzguVar.zzu.zzc().zzi();
                zzguVar.zzu(161000L);
            }
            int i = this.zza;
            char zzr = zzguVar.zzr();
            long zzt = zzguVar.zzt();
            String str = this.zzb;
            Object obj = this.zzc;
            Object obj2 = this.zzd;
            Object obj3 = this.zze;
            char charAt = "01VDIWEA?".charAt(i);
            String zzo = zzgu.zzo(true, str, obj, obj2, obj3);
            int length = String.valueOf(charAt).length();
            StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(zzr).length() + String.valueOf(zzt).length() + 1 + zzo.length());
            sb.append(ExifInterface.GPS_MEASUREMENT_2D);
            sb.append(charAt);
            sb.append(zzr);
            sb.append(zzt);
            sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb.append(zzo);
            String sb2 = sb.toString();
            if (sb2.length() > 1024) {
                sb2 = str.substring(0, 1024);
            }
            zzhf zzhfVar = zzd.zzb;
            if (zzhfVar != null) {
                zzhfVar.zza(sb2, 1L);
                return;
            }
            return;
        }
        Log.println(6, zzguVar.zzn(), "Persisted config not initialized. Not logging error/warn");
    }
}
