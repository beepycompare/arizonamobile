package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.internal.BaseGmsClient;
final class zak implements BaseGmsClient.BaseConnectionCallbacks {
    final ConnectionCallbacks zaa;

    zak(ConnectionCallbacks connectionCallbacks) {
        this.zaa = connectionCallbacks;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.zaa.onConnected(bundle);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.zaa.onConnectionSuspended(i);
    }
}
