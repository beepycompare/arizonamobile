package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import java.util.Objects;
final class zaav implements GoogleApiClient.OnConnectionFailedListener {
    final StatusPendingResult zaa;

    zaav(zaaz zaazVar, StatusPendingResult statusPendingResult) {
        this.zaa = statusPendingResult;
        Objects.requireNonNull(zaazVar);
    }

    @Override
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        this.zaa.setResult(new Status(8));
    }
}
