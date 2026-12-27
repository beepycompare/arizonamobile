package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.zzaif;
import java.util.Objects;
public final class zzw extends BroadcastReceiver {
    private final zzic zza;

    public zzw(zzic zzicVar) {
        this.zza = zzicVar;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            this.zza.zzaW().zze().zza("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            this.zza.zzaW().zze().zza("App receiver called with null action");
            return;
        }
        int hashCode = action.hashCode();
        if (hashCode != -1928239649) {
            if (hashCode == 1279883384 && action.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
                zzic zzicVar = this.zza;
                zzicVar.zzaW().zzk().zza("[sgtm] App Receiver notified batches are available");
                zzicVar.zzaX().zzj(new Runnable() {
                    @Override
                    public final void run() {
                        zzw.this.zza();
                    }
                });
                return;
            }
        } else if (action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
            final zzic zzicVar2 = this.zza;
            zzaif.zza();
            if (zzicVar2.zzc().zzp(null, zzfy.zzaP)) {
                zzicVar2.zzaW().zzk().zza("App receiver notified triggers are available");
                zzicVar2.zzaX().zzj(new Runnable() {
                    @Override
                    public final void run() {
                        zzic zzicVar3 = zzic.this;
                        if (!zzicVar3.zzk().zzU()) {
                            zzicVar3.zzaW().zze().zza("registerTrigger called but app not eligible");
                            return;
                        }
                        zzicVar3.zzj().zzv();
                        final zzlj zzj = zzicVar3.zzj();
                        Objects.requireNonNull(zzj);
                        new Thread(new Runnable() {
                            @Override
                            public final void run() {
                                zzlj.this.zzw();
                            }
                        }).start();
                    }
                });
                return;
            }
            return;
        }
        this.zza.zzaW().zze().zza("App receiver called with unknown action");
    }

    final void zza() {
        this.zza.zzx().zzh(((Long) zzfy.zzC.zzb(null)).longValue());
    }
}
