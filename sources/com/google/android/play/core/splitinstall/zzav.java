package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
final class zzav extends zzbb {
    zzav(zzbc zzbcVar, TaskCompletionSource taskCompletionSource) {
        super(zzbcVar, taskCompletionSource);
    }

    @Override
    public final void zzd(Bundle bundle) throws RemoteException {
        super.zzd(bundle);
        this.zza.trySetResult(null);
    }
}
