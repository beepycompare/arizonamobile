package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
final class zzaw extends zzbb {
    zzaw(zzbc zzbcVar, TaskCompletionSource taskCompletionSource) {
        super(zzbcVar, taskCompletionSource);
    }

    @Override
    public final void zze(Bundle bundle) throws RemoteException {
        super.zze(bundle);
        this.zza.trySetResult(null);
    }
}
