package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.PendingResultUtil;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;
final class zas implements PendingResult.StatusListener {
    final PendingResult zaa;
    final TaskCompletionSource zab;
    final PendingResultUtil.ResultConverter zac;
    final zav zad;

    zas(PendingResult pendingResult, TaskCompletionSource taskCompletionSource, PendingResultUtil.ResultConverter resultConverter, zav zavVar) {
        this.zaa = pendingResult;
        this.zab = taskCompletionSource;
        this.zac = resultConverter;
        this.zad = zavVar;
    }

    @Override
    public final void onComplete(Status status) {
        if (status.isSuccess()) {
            this.zab.setResult(this.zac.convert(this.zaa.await(0L, TimeUnit.MILLISECONDS)));
            return;
        }
        this.zab.setException(ApiExceptionUtil.fromStatus(status));
    }
}
