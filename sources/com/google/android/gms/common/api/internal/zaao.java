package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;
final class zaao extends com.google.android.gms.signin.internal.zac {
    private final WeakReference zaa;

    zaao(zaar zaarVar) {
        this.zaa = new WeakReference(zaarVar);
    }

    @Override
    public final void zab(com.google.android.gms.signin.internal.zak zakVar) {
        zaar zaarVar = (zaar) this.zaa.get();
        if (zaarVar == null) {
            return;
        }
        zaarVar.zar().zar(new zaan(this, zaarVar, zaarVar, zakVar));
    }
}
