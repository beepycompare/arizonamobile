package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;
final class zze extends ResultReceiver {
    final TaskCompletionSource zza;

    zze(zzg zzgVar, Handler handler, TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.zza = taskCompletionSource;
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        if (i == 1) {
            this.zza.trySetResult(-1);
            return;
        }
        TaskCompletionSource taskCompletionSource = this.zza;
        if (i != 2) {
            taskCompletionSource.trySetResult(1);
        } else {
            taskCompletionSource.trySetResult(0);
        }
    }
}
