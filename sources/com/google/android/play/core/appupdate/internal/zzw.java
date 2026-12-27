package com.google.android.play.core.appupdate.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
final class zzw implements ServiceConnection {
    final zzx zza;

    zzw(zzx zzxVar, zzv zzvVar) {
        this.zza = zzxVar;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzx.zzf(this.zza).zzd("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        zzx zzxVar = this.zza;
        zzxVar.zzc().post(new zzt(this, iBinder));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        zzx.zzf(this.zza).zzd("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        zzx zzxVar = this.zza;
        zzxVar.zzc().post(new zzu(this));
    }
}
