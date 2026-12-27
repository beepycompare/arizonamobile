package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.Intent;
final class zzv implements zzf {
    final SplitInstallSessionState zza;
    final Intent zzb;
    final Context zzc;
    final zzx zzd;

    zzv(zzx zzxVar, SplitInstallSessionState splitInstallSessionState, Intent intent, Context context) {
        this.zzd = zzxVar;
        this.zza = splitInstallSessionState;
        this.zzb = intent;
        this.zzc = context;
    }

    @Override
    public final void zza() {
        r0.zzd.post(new zzw(this.zzd, this.zza, 5, 0));
    }

    @Override
    public final void zzb(int i) {
        r0.zzd.post(new zzw(this.zzd, this.zza, 6, i));
    }

    @Override
    public final void zzc() {
        com.google.android.play.core.splitinstall.internal.zzu zzuVar;
        if (!this.zzb.getBooleanExtra("triggered_from_app_after_verification", false)) {
            this.zzb.putExtra("triggered_from_app_after_verification", true);
            this.zzc.sendBroadcast(this.zzb);
            return;
        }
        zzuVar = this.zzd.zza;
        zzuVar.zzb("Splits copied and verified more than once.", new Object[0]);
    }
}
