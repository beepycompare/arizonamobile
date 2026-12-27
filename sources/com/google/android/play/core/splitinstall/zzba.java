package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
final class zzba extends zzbb {
    zzba(zzbc zzbcVar, TaskCompletionSource taskCompletionSource) {
        super(zzbcVar, taskCompletionSource);
    }

    @Override
    public final void zzi(int i, Bundle bundle) throws RemoteException {
        super.zzi(i, bundle);
        this.zza.trySetResult(Integer.valueOf(i));
    }
}
