package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
final class zzau extends zzbb {
    zzau(zzbc zzbcVar, TaskCompletionSource taskCompletionSource) {
        super(zzbcVar, taskCompletionSource);
    }

    @Override
    public final void zzc(Bundle bundle) throws RemoteException {
        super.zzc(bundle);
        this.zza.trySetResult(null);
    }
}
