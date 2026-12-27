package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
final class zak extends zaa {
    final TaskCompletionSource zaa;

    zak(zay zayVar, TaskCompletionSource taskCompletionSource) {
        this.zaa = taskCompletionSource;
        Objects.requireNonNull(zayVar);
    }

    @Override
    public final void zae(Status status) {
        TaskUtil.trySetResultOrApiException(status, null, this.zaa);
    }
}
