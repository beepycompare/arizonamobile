package com.google.android.play.core.splitcompat;

import android.util.Log;
import java.util.Set;
final class zzr implements Runnable {
    final Set zza;
    final SplitCompat zzb;

    zzr(SplitCompat splitCompat, Set set) {
        this.zzb = splitCompat;
        this.zza = set;
    }

    @Override
    public final void run() {
        try {
            this.zzb.zzg(this.zza);
        } catch (Exception e) {
            Log.e("SplitCompat", "Failed to remove from splitcompat storage split that is already installed", e);
        }
    }
}
