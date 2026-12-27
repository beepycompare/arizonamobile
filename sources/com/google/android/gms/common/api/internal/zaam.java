package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Objects;
final class zaam extends zaaq {
    final zaar zaa;
    private final ArrayList zac;

    public zaam(zaar zaarVar, ArrayList arrayList) {
        super(zaarVar, null);
        Objects.requireNonNull(zaarVar);
        this.zaa = zaarVar;
        this.zac = arrayList;
    }

    @Override
    public final void zaa() {
        zaar zaarVar = this.zaa;
        zaarVar.zar().zag.zad = zaarVar.zap();
        ArrayList arrayList = this.zac;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Api.Client) arrayList.get(i)).getRemoteService(zaarVar.zax(), zaarVar.zar().zag.zad);
        }
    }
}
