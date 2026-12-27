package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
final class zzat extends zzbb {
    zzat(zzbc zzbcVar, TaskCompletionSource taskCompletionSource) {
        super(zzbcVar, taskCompletionSource);
    }

    @Override
    public final void zzb(int i, Bundle bundle) throws RemoteException {
        super.zzb(i, bundle);
        this.zza.trySetResult(null);
    }
}
