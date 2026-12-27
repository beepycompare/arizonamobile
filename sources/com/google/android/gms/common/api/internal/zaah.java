package com.google.android.gms.common.api.internal;

import java.util.Objects;
final class zaah implements Runnable {
    final zaar zaa;

    zaah(zaar zaarVar) {
        Objects.requireNonNull(zaarVar);
        this.zaa = zaarVar;
    }

    @Override
    public final void run() {
        zaar zaarVar = this.zaa;
        zaarVar.zau().cancelAvailabilityErrorNotifications(zaarVar.zat());
    }
}
