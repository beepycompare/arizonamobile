package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.install.InstallException;
final class zzq extends zzo {
    final zzr zzd;
    private final String zze;

    zzq(zzr zzrVar, TaskCompletionSource taskCompletionSource, String str) {
        super(zzrVar, new com.google.android.play.core.appupdate.internal.zzm("OnRequestInstallCallback"), taskCompletionSource);
        this.zzd = zzrVar;
        this.zze = str;
    }

    @Override
    public final void zzc(Bundle bundle) throws RemoteException {
        int i;
        int i2;
        super.zzc(bundle);
        i = bundle.getInt("error.code", -2);
        if (i != 0) {
            TaskCompletionSource taskCompletionSource = this.zzb;
            i2 = bundle.getInt("error.code", -2);
            taskCompletionSource.trySetException(new InstallException(i2));
            return;
        }
        this.zzb.trySetResult(zzr.zzf(this.zzd, bundle, this.zze));
    }
}
