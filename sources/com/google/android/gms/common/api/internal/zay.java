package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import java.util.Objects;
final class zay implements PendingResult.StatusListener {
    final BasePendingResult zaa;
    final zaaa zab;

    zay(zaaa zaaaVar, BasePendingResult basePendingResult) {
        this.zaa = basePendingResult;
        Objects.requireNonNull(zaaaVar);
        this.zab = zaaaVar;
    }

    @Override
    public final void onComplete(Status status) {
        this.zab.zaf().remove(this.zaa);
    }
}
