package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;
public final class zzhj implements ServiceConnection {
    final zzhk zza;
    private final String zzb;

    zzhj(zzhk zzhkVar, String str) {
        Objects.requireNonNull(zzhkVar);
        this.zza = zzhkVar;
        this.zzb = str;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder != null) {
            try {
                com.google.android.gms.internal.measurement.zzbs zzb = com.google.android.gms.internal.measurement.zzbr.zzb(iBinder);
                zzhk zzhkVar = this.zza;
                if (zzb == null) {
                    zzhkVar.zza.zzaW().zze().zza("Install Referrer Service implementation was not found");
                    return;
                }
                zzic zzicVar = zzhkVar.zza;
                zzicVar.zzaW().zzk().zza("Install Referrer Service connected");
                zzicVar.zzaX().zzj(new zzhi(this, zzb, this));
                return;
            } catch (RuntimeException e) {
                this.zza.zza.zzaW().zze().zzb("Exception occurred while calling Install Referrer API", e);
                return;
            }
        }
        this.zza.zza.zzaW().zze().zza("Install Referrer connection returned with null binder");
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        this.zza.zza.zzaW().zzk().zza("Install Referrer Service disconnected");
    }

    final String zza() {
        return this.zzb;
    }
}
