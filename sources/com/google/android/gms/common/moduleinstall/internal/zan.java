package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
final class zan extends IStatusCallback.Stub {
    final TaskCompletionSource zaa;

    zan(zay zayVar, TaskCompletionSource taskCompletionSource) {
        this.zaa = taskCompletionSource;
        Objects.requireNonNull(zayVar);
    }

    @Override
    public final void onResult(Status status) {
        TaskUtil.trySetResultOrApiException(status, true, this.zaa);
    }
}
