package com.google.android.gms.internal.measurement;

import java.util.logging.Level;
public abstract class zzxo extends zzxz implements zzyi {
    protected zzxo(Level level, boolean z) {
        super(level, false);
    }

    @Override
    protected final zzabn zza() {
        return zzabl.zza();
    }

    @Override
    protected final boolean zzb(zzyd zzydVar) {
        zzzj zzl = zzl();
        int zza = zzl.zza();
        int i = 0;
        while (true) {
            if (i >= zza) {
                break;
            } else if (zzl.zzb(i).zzd() != "eye3tag") {
                i++;
            } else if (zzl.zzd(zzxx.zza) == null) {
                zzyl zzylVar = zzxx.zzi;
                if (zzl.zzd(zzylVar) == null) {
                    zzm(zzylVar, zzyv.SMALL);
                }
            }
        }
        return super.zzb(zzydVar);
    }
}
