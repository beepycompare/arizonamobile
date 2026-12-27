package com.google.android.play.core.splitinstall.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
final class zzae implements ServiceConnection {
    final zzaf zza;

    zzae(zzaf zzafVar, zzad zzadVar) {
        this.zza = zzafVar;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzaf.zzf(this.zza).zzd("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        zzaf zzafVar = this.zza;
        zzafVar.zzc().post(new zzab(this, iBinder));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        zzaf.zzf(this.zza).zzd("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        zzaf zzafVar = this.zza;
        zzafVar.zzc().post(new zzac(this));
    }
}
