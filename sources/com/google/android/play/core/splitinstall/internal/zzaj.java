package com.google.android.play.core.splitinstall.internal;

import android.util.Log;
import java.util.List;
final class zzaj implements Runnable {
    final List zza;
    final com.google.android.play.core.splitinstall.zzf zzb;
    final zzak zzc;

    zzaj(zzak zzakVar, List list, com.google.android.play.core.splitinstall.zzf zzfVar) {
        this.zzc = zzakVar;
        this.zza = list;
        this.zzb = zzfVar;
    }

    @Override
    public final void run() {
        zzam zzamVar;
        try {
            zzamVar = this.zzc.zzc;
            boolean zzb = zzamVar.zzb(this.zza);
            zzak zzakVar = this.zzc;
            if (zzb) {
                zzak.zzc(zzakVar, this.zzb);
            } else {
                zzak.zzb(zzakVar, this.zza, this.zzb);
            }
        } catch (Exception e) {
            Log.e("SplitCompat", "Error checking verified files.", e);
            this.zzb.zzb(-11);
        }
    }
}
