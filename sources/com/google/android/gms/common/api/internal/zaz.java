package com.google.android.gms.common.api.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
final class zaz implements OnCompleteListener {
    final TaskCompletionSource zaa;
    final zaaa zab;

    zaz(zaaa zaaaVar, TaskCompletionSource taskCompletionSource) {
        this.zaa = taskCompletionSource;
        Objects.requireNonNull(zaaaVar);
        this.zab = zaaaVar;
    }

    @Override
    public final void onComplete(Task task) {
        this.zab.zag().remove(this.zaa);
    }
}
