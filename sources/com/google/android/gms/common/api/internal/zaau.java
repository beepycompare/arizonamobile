package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
final class zaau implements GoogleApiClient.ConnectionCallbacks {
    final AtomicReference zaa;
    final StatusPendingResult zab;
    final zaaz zac;

    zaau(zaaz zaazVar, AtomicReference atomicReference, StatusPendingResult statusPendingResult) {
        this.zaa = atomicReference;
        this.zab = statusPendingResult;
        Objects.requireNonNull(zaazVar);
        this.zac = zaazVar;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        StatusPendingResult statusPendingResult = this.zab;
        this.zac.zah((GoogleApiClient) Preconditions.checkNotNull((GoogleApiClient) this.zaa.get()), statusPendingResult, true);
    }

    @Override
    public final void onConnectionSuspended(int i) {
    }
}
