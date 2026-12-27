package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.BaseImplementation;
import java.util.Collections;
public final class zaas implements zaba {
    private final zabd zaa;

    public zaas(zabd zabdVar) {
        this.zaa = zabdVar;
    }

    @Override
    public final void zaa() {
        zabd zabdVar = this.zaa;
        for (Api.Client client : zabdVar.zaa.values()) {
            client.disconnect();
        }
        zabdVar.zag.zad = Collections.emptySet();
    }

    @Override
    public final BaseImplementation.ApiMethodImpl zab(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        this.zaa.zag.zaa.add(apiMethodImpl);
        return apiMethodImpl;
    }

    @Override
    public final BaseImplementation.ApiMethodImpl zac(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override
    public final boolean zad() {
        return true;
    }

    @Override
    public final void zae() {
        this.zaa.zao();
    }

    @Override
    public final void zaf(Bundle bundle) {
    }

    @Override
    public final void zag(ConnectionResult connectionResult, Api api, boolean z) {
    }

    @Override
    public final void zah(int i) {
    }
}
