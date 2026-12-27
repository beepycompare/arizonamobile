package com.google.android.gms.tasks;

import java.util.Objects;
final class zzs implements OnTokenCanceledListener {
    final TaskCompletionSource zza;

    zzs(TaskCompletionSource taskCompletionSource) {
        Objects.requireNonNull(taskCompletionSource);
        this.zza = taskCompletionSource;
    }

    @Override
    public final void onCanceled() {
        this.zza.zza().zze();
    }
}
