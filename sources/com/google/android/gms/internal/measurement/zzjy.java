package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
final class zzjy extends zzkp {
    final TaskCompletionSource zza;

    zzjy(zzkk zzkkVar, TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
        Objects.requireNonNull(zzkkVar);
    }

    @Override
    public final void zzb(Status status, byte[] bArr) {
        if (status.isSuccess()) {
            try {
                TaskUtil.setResultOrApiException(status, zzno.zzc(bArr, zzadf.zza()), this.zza);
                return;
            } catch (zzaeh e) {
                this.zza.setException(e);
                return;
            }
        }
        TaskUtil.setResultOrApiException(status, (Object) null, this.zza);
    }
}
